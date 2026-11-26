package com.xinchentechnote.packetdsl.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PacketDslQuickFixesAndOutputTest {
    @Test
    fun metaSkeletonFixForUnknownFieldType() {
        val dsl = "root packet P {\n  UnknownType field,\n}"
        val model = parsePacketDsl(dsl)
        val diagnostics = model.syntaxErrors.map { DiagnosticInfo(it.msg, it.line - 1, it.startCol) }
        val fixes = buildQuickFixes(diagnostics, dsl)
        val fix = fixes.firstOrNull { it.kind == QuickFixKind.META_SKELETON }
        assertNotNull(fix)
        assertTrue(fix!!.title.contains("UnknownType"))
        assertTrue(fix.edits[0].newText.contains("MetaData UnknownType {"))
    }

    @Test
    fun packetSkeletonFixForUnknownMatchValue() {
        val dsl = "packet A {uint32 t,}\nroot packet P {uint32 k,match k as M {1 : Missing,}}"
        val model = parsePacketDsl(dsl)
        val diagnostics = model.syntaxErrors.map { DiagnosticInfo(it.msg, it.line - 1, it.startCol) }
        val fixes = buildQuickFixes(diagnostics, dsl)
        val fix = fixes.firstOrNull { it.kind == QuickFixKind.PACKET_SKELETON }
        assertNotNull(fix)
        assertTrue(fix!!.edits[0].newText.contains("packet Missing {"))
    }

    @Test
    fun insertCommaFixForMissingComma() {
        val dsl = "root packet P {\n  uint32 id `id`\n  uint64 qty,\n}"
        val model = parsePacketDsl(dsl)
        val diagnostics = model.syntaxErrors.map { DiagnosticInfo(it.msg, it.line - 1, it.startCol) }
        val fixes = buildQuickFixes(diagnostics, dsl)
        val fix = fixes.firstOrNull { it.kind == QuickFixKind.INSERT_COMMA }
        assertNotNull(fix)
        assertEquals(1, fix!!.edits[0].startLine)
    }

    @Test
    fun parseCompileErrors() {
        val output = """
            Syntax error at line 12, column 5: Duplicate packet definition: X
            some other output
            Syntax error at line 3, column 1: Unknown field type: Foo
        """.trimIndent()
        val errors = parseCompileErrors(output)
        assertEquals(2, errors.size)
        assertEquals(12, errors[0].line)
        assertEquals(5, errors[0].col)
        assertEquals("Duplicate packet definition: X", errors[0].msg)
        assertEquals("Unknown field type: Foo", errors[1].msg)
    }
}
