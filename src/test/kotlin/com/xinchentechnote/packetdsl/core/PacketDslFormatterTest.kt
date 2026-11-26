package com.xinchentechnote.packetdsl.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PacketDslFormatterTest {
    @Test
    fun formatsSimpleFile() {
        val dsl = "packet A {uint32 id `id`,int64 price,}\npacket B {A a,}"
        val formatted = formatDsl(dsl)
        assertEquals(
            """
            packet A {
                uint32 id `id`,
                int64 price,
            }

            packet B {
                A a,
            }
            """.trimIndent(),
            formatted,
        )
    }

    @Test
    fun formatsRootAndMetaData() {
        val dsl = "MetaData H {uint32 len `长度`,}\n\nroot packet P {H header,uint16 bodyLen,}"
        val formatted = formatDsl(dsl)
        assertTrue(formatted.startsWith("MetaData H {\n    uint32 len `长度`,\n}"))
        assertTrue(formatted.contains("root packet P {\n    H header,\n    uint16 bodyLen,\n}"))
    }

    @Test
    fun formatsMatchBlock() {
        // 注意: match 字段按语法要求以逗号结尾;match 分支在字段 4 空格基础上再缩进一级
        val dsl = "packet L {uint32 t,}\nroot packet P {uint32 msgType,match msgType as D {1 : L,2 : X,},}"
        val formatted = formatDsl(dsl)
        assertTrue(formatted.contains("match msgType as D {\n        1 : L,\n        2 : X,\n    },"))
    }

    @Test
    fun formatsAttributesEachOnOwnLine() {
        val dsl = "root packet P {@tag(3) @rightPad('0') char[8] code,}"
        val formatted = formatDsl(dsl)
        assertTrue(formatted.contains("    @tag(3)\n    @rightPad('0')\n    char[8] code,"))
    }

    @Test
    fun formatsOptions() {
        val dsl = "options {LittleEndian=false;JavaPackage=\"com.x\"}"
        val formatted = formatDsl(dsl)
        assertEquals(
            "options {\n    LittleEndian = false;\n    JavaPackage = \"com.x\"\n}",
            formatted,
        )
    }

    @Test
    fun keepsLineComments() {
        // 行尾注释跟随其所在语句的结束 token(与 fin-proto 参考实现一致)
        val dsl = "// 顶部注释\npacket A {\n    // 字段注释\n    uint32 id,\n} // 行尾注释"
        val formatted = formatDsl(dsl)
        assertTrue(formatted.contains("// 顶部注释"))
        assertTrue(formatted.contains("    // 字段注释"))
        assertTrue(formatted.contains("    uint32 id,"))
        assertTrue(formatted.contains("}// 行尾注释"))
    }

    @Test
    fun formatsLargeListPerFiveItems() {
        val dsl = "packet A {uint32 t,}\nroot packet P {uint32 k,match k as M {[1,2,3,4,5,6,7,8,9,10,11,12] : A,},}"
        val formatted = formatDsl(dsl)
        assertTrue(formatted.contains("[\n            1, 2, 3, 4, 5,\n            6, 7, 8, 9, 10,\n            11, 12] : A,"))
    }

    @Test
    fun returnsOriginalTextOnSyntaxError() {
        val dsl = "packet A { uint32 id }" // 缺逗号
        assertEquals(dsl, formatDsl(dsl))
        assertEquals(emptyList<FormatSegment>(), formatDslSegments(dsl, 0, 1))
    }

    @Test
    fun segmentsOnlyCoverRequestedRange() {
        val dsl = "packet A {uint32 id,}\n\npacket B {uint64 qty,}"
        // 两个顶层元素,请求第 0 行(即 packet A)
        val segments = formatDslSegments(dsl, 0, 0)
        assertEquals(1, segments.size)
        assertTrue(segments[0].text.startsWith("packet A {"))
        assertTrue(segments[0].text.contains("uint32 id"))
        // 偏移落在原文中 packet A 的区间
        assertEquals("packet A {uint32 id,}", dsl.substring(segments[0].startOffset, segments[0].endOffset))
    }
}
