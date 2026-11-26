package com.xinchentechnote.packetdsl.ide

import com.intellij.openapi.command.WriteCommandAction
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiErrorElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.PacketDslFileType
import com.xinchentechnote.packetdsl.annotator.PacketDslAnnotator
import com.xinchentechnote.packetdsl.format.PacketDslExternalFormatProcessor
import com.xinchentechnote.packetdsl.highlight.PacketDslSyntaxHighlighter
import com.xinchentechnote.packetdsl.navigation.PacketDslResolver
import com.xinchentechnote.packetdsl.psi.PacketDslNamedElement
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue

/**
 * 在真实 IDE 运行时(平台测试框架)冒烟:
 * PSI 两阶段解析 / 引用解析 / 诊断 / 格式化 / 词法器连续性。
 */
class PacketDslIdeSmokeTest : BasePlatformTestCase() {

    private val sample: String by lazy {
        javaClass.getResourceAsStream("/szse_sample.pdsl")!!.readBytes().decodeToString()
    }

    fun `test psi tree has no error elements for real protocol`() {
        val file = myFixture.configureByText(PacketDslFileType, sample) as PacketDslFile
        val errors = PsiTreeUtil.collectElements(file) { it is PsiErrorElement }
            .map { (it as PsiErrorElement).errorDescription }
        assertTrue(
            "合法协议文件不应有 PSI 错误元素: $errors",
            errors.isEmpty(),
        )
        assertTrue("应为 PacketDslFile", file is PacketDslFile)
    }

    fun `test named elements are built for definitions`() {
        val file = myFixture.configureByText(PacketDslFileType, sample) as PacketDslFile
        val names = PsiTreeUtil.collectElements(file) { it is PacketDslNamedElement }
            .map { (it as PacketDslNamedElement).name }
        assertTrue("应包含 root packet SzseBinary", "SzseBinary" in names)
        assertTrue("应包含 MetaData 块", "DataType" in names)
    }

    fun `test references search finds match dispatch usage`() {
        val text = """
            packet Logon {
              uint32 msgType,
            }
            root packet Dispatch {
              uint32 k,
              match k as M {
                1 : Logon,
              },
            }
        """.trimIndent()
        val file = myFixture.configureByText(PacketDslFileType, text) as PacketDslFile
        val targetOffset = text.indexOf("packet Logon") + "packet ".length
        val target = PacketDslResolver.elementFor(file, targetOffset) as? PacketDslNamedElement
        assertNotNull("应定位到 packet Logon 定义元素", target)
        val refs = com.intellij.psi.search.searches.ReferencesSearch.search(target!!).toList()
        assertTrue("ReferencesSearch 应找到 match 分派值引用,实际 ${refs.size}", refs.size >= 1)
        assertEquals(target, refs.first().resolve())
    }

    fun `test rename updates declaration and references`() {
        val text = """
            packet Logon {
              uint32 msgType,
            }
            root packet Dispatch {
              uint32 k,
              match k as M {
                1 : Logon,
              },
            }
        """.trimIndent()
        val file = myFixture.configureByText(PacketDslFileType, text) as PacketDslFile
        val targetOffset = text.indexOf("packet Logon") + "packet ".length
        val target = PacketDslResolver.elementFor(file, targetOffset) as? PacketDslNamedElement
        assertNotNull(target)
        myFixture.renameElement(target!!, "SessionLogon")
        val updated = file.viewProvider.document!!.text
        assertTrue("声明处应已重命名", updated.contains("packet SessionLogon"))
        assertTrue("match 分派值应同步重命名", updated.contains("1 : SessionLogon"))
        assertTrue("不应残留独立的旧名字", !Regex("\\bLogon\\b").containsMatchIn(updated))
    }

    fun `test external annotator reports unknown type with quick fix`() {
        val text = "root packet P {\n  UnknownType f,\n}"
        val file = myFixture.configureByText(PacketDslFileType, text) as PacketDslFile
        val annotator = PacketDslAnnotator()
        val info = annotator.collectInformation(file)!!
        val problems = annotator.doAnnotate(info)!!
        assertTrue(problems.any { it.message.contains("Unknown field type: UnknownType") })
        assertTrue("应附带快速修复", problems.any { it.fixes.isNotEmpty() })
    }

    fun `test external format processor reformats document`() {
        val text = "packet A {uint32 id,}"
        val file = myFixture.configureByText(PacketDslFileType, text) as PacketDslFile
        val processor = PacketDslExternalFormatProcessor()
        assertTrue(processor.activeForFile(file))
        WriteCommandAction.runWriteCommandAction(project) {
            processor.format(file, TextRange(0, text.length), false, false, false, 0)
        }
        assertEquals(
            "packet A {\n    uint32 id,\n}",
            file.viewProvider.document!!.text,
        )
    }

    fun `test highlighter lexer token stream is contiguous`() {
        val lexer = PacketDslSyntaxHighlighter().highlightingLexer
        lexer.start(sample)
        var expected = 0
        while (lexer.tokenType != null) {
            assertEquals("offset $expected 处应为 token 起点(词法流不允许间隙)", expected, lexer.tokenStart)
            expected = lexer.tokenEnd
            lexer.advance()
        }
        assertEquals("token 流应覆盖全文", sample.length, expected)
    }
}
