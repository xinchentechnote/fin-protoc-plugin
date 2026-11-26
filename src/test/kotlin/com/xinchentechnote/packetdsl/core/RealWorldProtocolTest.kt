package com.xinchentechnote.packetdsl.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** 真实协议文件(szse_bin_v1.29)回归: 解析零错误 + 格式化稳定 + 大纲完整。 */
class RealWorldProtocolTest {
    private val text: String by lazy {
        javaClass.getResourceAsStream("/szse_sample.pdsl")!!.readBytes().decodeToString()
    }

    @Test
    fun parsesRealProtocolWithoutErrors() {
        val model = parsePacketDsl(text)
        assertEquals(0, model.syntaxErrors.size)
        assertTrue(model.packets.size > 10)
        assertTrue(model.metaBlockPositions.size >= 3)
        assertTrue(model.options.isNotEmpty())
        assertTrue(model.rootPacket != null)
    }

    @Test
    fun formattingIsIdempotent() {
        val once = formatDsl(text)
        assertEquals(0, parsePacketDsl(text).syntaxErrors.size)
        val twice = formatDsl(once)
        assertEquals("格式化应是幂等的", once, twice)
    }

    @Test
    fun navigationWorksOnRealFile() {
        val model = parsePacketDsl(text)
        val root = model.rootPacket!!
        val target = resolveDefinition(model, root.name, 1)
        assertEquals(DefinitionKind.PACKET, target!!.kind)
        // root packet 字段类型多数来自 MetaData 复合类型,应能解析出基本类型
        val resolvable = model.packets.flatMap { it.fields }.count { it.type.isNotEmpty() }
        assertTrue(resolvable > 100)
        val symbols = buildDocumentSymbols(model, text)
        assertTrue(symbols.size >= model.packets.size + 3)
    }

    @Test
    fun segmentFormattingCoversWholeFile() {
        val segments = formatDslSegments(text, 0, text.count { it == '\n' })
        assertTrue(segments.isNotEmpty())
        for (seg in segments) {
            assertTrue(seg.startOffset < seg.endOffset)
            assertEquals(text.substring(seg.startOffset, seg.endOffset).isNotBlank(), true)
        }
    }
}
