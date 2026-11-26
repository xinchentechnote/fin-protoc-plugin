package com.xinchentechnote.packetdsl.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PacketDslModelParserTest {
    @Test
    fun parseSimplePacket() {
        val dsl = """
            options {
              LittleEndian = true;
            }

            MetaData DataType {
              uint32 Date `日期`,
              int64 Price `价格`,
            }

            root packet MyPacket {
              Date,
              Price,
            }
        """.trimIndent()

        val model = parsePacketDsl(dsl)

        val dateMeta = model.metaDataMap["Date"]
        assertNotNull(dateMeta)
        assertEquals("uint32", dateMeta!!.type)
        assertEquals("日期", dateMeta.description)
        assertEquals("int64", model.metaDataMap["Price"]!!.type)

        assertNull(model.options["endian"])
        assertEquals("true", model.options["LittleEndian"])

        assertEquals(1, model.packets.size)
        val packet = model.packets[0]
        assertEquals("MyPacket", packet.name)
        assertTrue(packet.isRoot)
        assertEquals(listOf("Date", "Price"), packet.fields.map { it.name })
        assertEquals(0, model.syntaxErrors.size)
    }

    @Test
    fun parsesTagAndPaddingAttributes() {
        val dsl = """
            root packet Tagged {
              @tag(3)
              @rightPad('0')
              char[8] code `固定长度字符串`,
              @tag(5)
              uint32 seq,
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        assertEquals(0, model.syntaxErrors.size)
        assertEquals(2, model.packets[0].fields.size)
        val code = model.packets[0].fields[0]
        assertEquals(3, code.tag)
        assertEquals("'0'", code.paddingAttr)
        assertEquals("固定长度字符串", code.doc)
    }

    @Test
    fun validatesRefMetaDataDeclaration() {
        val dsl = """
            MetaData Price {
              int64 value `价格`,
            }
            MetaData Business {
              Price BidPx `买报价`,
            }
            root packet P {
              Business biz,
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        assertEquals(0, model.syntaxErrors.size)
        val biz = model.metaDataMap["BidPx"]
        assertNotNull(biz)
        assertEquals("Price", biz!!.type)
        // ref 声明引用 MetaData 块名时,getMetaDataType 链不到基本类型(与 fin-proto 一致),
        // 校验由 validateMetaData 通过 metaBlockPositions 放行
        assertNull(model.getMetaDataType("BidPx"))
        // packet 字段引用块名 Business 作为类型
        assertEquals("Business", model.packets[0].fields[0].type)
    }

    @Test
    fun reportsUnknownFieldType() {
        val dsl = """
            root packet P {
              UnknownType field,
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        assertTrue(model.syntaxErrors.any { it.msg.contains("Unknown field type: UnknownType") })
    }

    @Test
    fun validatesMatchBlock() {
        val dsl = """
            packet Logon {
              uint32 msgType,
            }
            root packet Dispatch {
              uint32 MsgType,
              match MsgType as DispatchMatch {
                1 : Logon,
                2 : UnknownPacket,
              }
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        assertTrue(model.syntaxErrors.any { it.msg.contains("Unknown match value: UnknownPacket") })
    }

    @Test
    fun validatesLengthOfOnlyInRootAndKnownTarget() {
        val dsl = """
            packet Inner {
              uint32 a,
            }
            root packet P {
              uint16 len @lengthOf(payload) `长度`,
              Inner payload,
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        assertEquals(0, model.syntaxErrors.size)

        val bad = parsePacketDsl(
            """
            root packet P {
              uint16 len @lengthOf(missing) `长度`,
              uint32 payload,
            }
            """.trimIndent(),
        )
        assertTrue(bad.syntaxErrors.any { it.msg.contains("Unknown lengthOf target: missing") })
    }

    @Test
    fun detectsDuplicateDefinitions() {
        val dsl = """
            packet P {
              uint32 a,
            }
            packet P {
              uint32 b,
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        assertTrue(model.syntaxErrors.any { it.msg.contains("Duplicate packet definition: P") })
    }

    @Test
    fun parsesRepeatAndInnerObject() {
        val dsl = """
            root packet P {
              repeat Orders {
                uint32 id,
                f64 price,
              },
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        assertEquals(0, model.syntaxErrors.size)
        val field = model.packets[0].fields[0]
        assertTrue(field.isRepeat)
        assertEquals("Orders", field.name)
        assertNotNull(field.inerObject)
        assertEquals(2, field.inerObject!!.fields.size)
    }
}
