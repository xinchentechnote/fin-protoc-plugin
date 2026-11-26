package com.xinchentechnote.packetdsl.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PacketDslNavigationTest {
    private fun buildModel(): BinaryModel {
        val dsl = """
            MetaData Header {
              uint32 BodyLength `消息体长度`,
              char[20] SenderCompID `发送方代码`,
            }

            packet Logon {
              uint32 msgType,
            }

            root packet Dispatch {
              Header header,
              uint32 MsgType `消息类型`,
              match MsgType as DispatchMatch {
                1 : Logon,
              }
              uint16 BodyLength @lengthOf(BodyLength) `长度`,
            }
        """.trimIndent()
        return parsePacketDsl(dsl)
    }

    @Test
    fun resolveDefinitionPrefersFieldOverGlobal() {
        val model = buildModel()
        // 光标在 Dispatch 内(第 11 行起),BodyLength 是 Dispatch 的字段
        val target = resolveDefinition(model, "BodyLength", 12)
        assertEquals(DefinitionKind.FIELD, target!!.kind)
        assertTrue(target.line > 10)
        // MetaData 内的 BodyLength 仍可全局命中
        val metaTarget = resolveDefinition(model, "BodyLength", 2)
        assertEquals(DefinitionKind.META, metaTarget!!.kind)
    }

    @Test
    fun resolvePacketAndMetaDataBlock() {
        val model = buildModel()
        assertEquals(DefinitionKind.PACKET, resolveDefinition(model, "Logon", 1)!!.kind)
        assertEquals(DefinitionKind.META_BLOCK, resolveDefinition(model, "Header", 1)!!.kind)
        assertNull(resolveDefinition(model, "Nope", 1))
    }

    @Test
    fun collectReferencesForPacket() {
        val text = """
            MetaData Header {
              uint32 BodyLength `消息体长度`,
            }
            packet Logon {
              uint32 msgType,
            }
            root packet Dispatch {
              Header header,
              uint32 MsgType,
              match MsgType as DispatchMatch {
                1 : Logon,
              }
            }
        """.trimIndent()
        val model = parsePacketDsl(text)
        val spans = collectReferences(model, text, "Logon", 6)
        assertEquals(2, spans.size) // 声明 + match 分派值
        assertEquals(ReferenceKind.DECLARATION, spans[0].kind)
        assertEquals(ReferenceKind.REFERENCE, spans[1].kind)
        assertEquals(11, spans[1].line)
    }

    @Test
    fun collectReferencesForLengthOfArg() {
        val dsl = """
            root packet P {
              uint16 len @lengthOf(payload),
              uint32 payload,
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        val spans = collectReferences(model, dsl, "payload", 2)
        assertEquals(2, spans.size)
        assertEquals(ReferenceKind.DECLARATION, spans[0].kind)
        assertEquals(3, spans[0].line)
        assertEquals(ReferenceKind.REFERENCE, spans[1].kind)
        assertEquals(2, spans[1].line) // @lengthOf(payload) 参数
    }

    @Test
    fun renameSpans() {
        val dsl = """
            packet Logon {
              uint32 msgType,
            }
            root packet Dispatch {
              match MsgType as D {
                1 : Logon,
              }
            }
        """.trimIndent()
        val model = parsePacketDsl(dsl)
        val spans = computeRename(model, dsl, "Logon", "SessionLogon", 4)
        assertEquals(2, spans.size)
        assertNull(detectRenameCollision(model, "Logon", "SessionLogon", 4))
        // 与现有 packet / MetaData 块同名即冲突(含与自身同名,参考实现语义)
        assertNotNull(detectRenameCollision(model, "Logon", "Dispatch", 4))
    }

    @Test
    fun foldingRangesSkipStringsAndComments() {
        val text = """
            packet A { // { not counted
              uint32 id `desc { with brace`,
            }
            packet B {
              uint64 q,
            }
        """.trimIndent()
        val ranges = computeFoldingRanges(text)
        assertEquals(listOf(0 to 2, 3 to 5), ranges.map { it.startLine to it.endLine })
    }

    @Test
    fun documentSymbolsBuildOutline() {
        val model = buildModel()
        val symbols = buildDocumentSymbols(model, "")
        assertTrue(symbols.any { it.kind == SymbolKind.METADATA && it.name == "Header" && it.children.size == 2 })
        val packetSym = symbols.first { it.kind == SymbolKind.PACKET && it.name == "Dispatch" }
        assertEquals(4, packetSym.children.size)
        assertEquals(SymbolKind.MATCH, packetSym.children[2].kind)
    }
}
