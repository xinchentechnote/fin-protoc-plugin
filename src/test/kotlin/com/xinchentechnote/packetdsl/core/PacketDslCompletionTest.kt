package com.xinchentechnote.packetdsl.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PacketDslCompletionTest {
    private fun model(dsl: String) = parsePacketDsl(dsl)

    private val sample = """
        MetaData Header {
          uint32 BodyLength,
          char[20] SenderCompID,
        }

        packet Logon {
          uint32 msgType,
        }

        root packet Dispatch {
          Header header,
          uint32 MsgType,
          match MsgType as D {
            1 : Logon,
          }
          uint16 len @lengthOf(MsgType),
        }
    """.trimIndent()

    @Test
    fun fileScopeSuggestsTopLevelKeywordsOnly() {
        val m = model(sample)
        val items = computeCompletions("", m)
        val labels = items.map { it.label }
        assertTrue(labels.containsAll(listOf("root", "packet", "MetaData", "options")))
        assertFalse(labels.contains("uint32"))
    }

    @Test
    fun packetBodySuggestsTypesMetaAndPackets() {
        val m = model(sample)
        val textBefore = sample.substringBefore("Header header,") + "Header header,\n  "
        val items = computeCompletions(textBefore, m)
        val labels = items.map { it.label }
        assertTrue(labels.contains("uint32"))
        assertTrue(labels.contains("zchar[N]"))
        assertTrue(labels.contains("match"))
        assertTrue(labels.contains("repeat"))
        assertTrue(labels.contains("Header"))
        assertTrue(labels.contains("Logon"))
    }

    @Test
    fun metaDataBodySuggestsTypesOnly() {
        val m = model(sample)
        val textBefore = "MetaData Header {\n  "
        val items = computeCompletions(textBefore, m)
        assertTrue(items.all { it.kind == CompletionKind.TYPE })
    }

    @Test
    fun matchBodySuggestsPacketNames() {
        val m = model(sample)
        val textBefore = sample.substringBefore("1 : Logon,") + "1 : L"
        val items = computeCompletions(textBefore, m)
        assertEquals(listOf("Logon"), items.map { it.label })
    }

    @Test
    fun lengthOfArgSuggestsFieldNames() {
        val m = model(sample)
        val textBefore = sample.substringBefore("@lengthOf(MsgType)") + "@lengthOf("
        val items = computeCompletions(textBefore, m)
        assertEquals(listOf("header", "MsgType", "len"), items.map { it.label })
    }

    @Test
    fun attributeCompletionAfterAt() {
        val m = model(sample)
        val items = computeCompletions("  @", m)
        assertTrue(items.map { it.label }.containsAll(listOf("@lengthOf", "@calculatedFrom", "@tag", "@leftPad", "@rightPad")))
    }

    @Test
    fun optionsBlockSuggestsNamesAndValues() {
        val m = model(sample)
        val names = computeCompletions("options {\n  ", m)
        assertTrue(names.map { it.label }.contains("LittleEndian"))
        val values = computeCompletions("options {\n  LittleEndian = ", m)
        assertEquals(listOf("true", "false"), values.map { it.label })
    }

    @Test
    fun noSuggestionsInCommentsOrMidDeclaration() {
        val m = model(sample)
        assertTrue(computeCompletions("  // comment", m).isEmpty())
        assertTrue(computeCompletions("  uint32 myfield", m).isEmpty())
    }

    @Test
    fun prefixFilterCaseInsensitive() {
        val m = model(sample)
        val items = computeCompletions("  u", m)
        assertTrue(items.all { it.label.lowercase().startsWith("u") })
    }
}
