package com.xinchentechnote.packetdsl.navigation

import com.intellij.codeInsight.navigation.actions.GotoDeclarationHandler
import com.intellij.openapi.actionSystem.DataContext
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.patterns.PlatformPatterns.psiElement
import com.intellij.patterns.PsiElementPattern
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiReference
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.PsiReferenceContributor
import com.intellij.psi.PsiReferenceProvider
import com.intellij.psi.PsiReferenceRegistrar
import com.intellij.util.ProcessingContext
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.PacketDslLanguage
import com.xinchentechnote.packetdsl.annotator.PacketDslModels
import com.xinchentechnote.packetdsl.core.resolveDefinition
import com.xinchentechnote.packetdsl.psi.PacketDslElementTypes

/**
 * 标识符引用(移植自 VSCode 版 resolveDefinition / collectReferences):
 * 支持 goto 声明 / 查找用法 / 重命名;当前文件解析不到时回退工作区其它文件。
 */
class PacketDslReference private constructor(
    element: PsiElement,
    rangeInElement: com.intellij.openapi.util.TextRange,
) : PsiReferenceBase<PsiElement>(element, rangeInElement) {

    override fun resolve(): PsiElement? {
        val file = element.containingFile as? PacketDslFile ?: return null
        val document = file.viewProvider.document ?: return null
        val word = element.text.substring(rangeInElement.startOffset, rangeInElement.endOffset)
        val line = document.getLineNumber(element.textOffset) + 1
        val target = resolveTarget(file, word, line) ?: return null
        val offset = PacketDslResolver.offsetFor(document, target.line, target.col) ?: return null
        return PacketDslResolver.elementFor(file, offset)
    }

    override fun handleElementRename(newName: String): PsiElement {
        val node = element.node
        if (node is com.intellij.psi.impl.source.tree.LeafElement) {
            return node.replaceWithText(newName).psi
        }
        return element
    }

    override fun bindToElement(newTarget: PsiElement): PsiElement = element

    override fun getVariants(): Array<Any> = emptyArray()

    companion object {
        fun onIdentifier(element: PsiElement): PacketDslReference =
            PacketDslReference(element, com.intellij.openapi.util.TextRange(0, element.textLength))

        fun onString(element: PsiElement): PacketDslReference? {
            val word = element.text.removeSurrounding("\"")
            if (!com.xinchentechnote.packetdsl.core.isValidIdentifier(word)) return null
            val textLength = element.textLength
            if (textLength < 2) return null
            return PacketDslReference(element, com.intellij.openapi.util.TextRange(1, textLength - 1))
        }
    }
}

class PacketDslReferenceContributor : PsiReferenceContributor() {
    override fun registerReferenceProviders(registrar: PsiReferenceRegistrar) {
        val identPattern: PsiElementPattern.Capture<PsiElement> =
            psiElement(PacketDslElementTypes.IDENTIFIER).withLanguage(PacketDslLanguage)
        registrar.registerReferenceProvider(identPattern, object : PsiReferenceProvider() {
            override fun getReferencesByElement(element: PsiElement, context: ProcessingContext): Array<PsiReference> =
                arrayOf(PacketDslReference.onIdentifier(element))
        })
        // @calculatedFrom("Field1") 单字段字符串同样可跳转/重命名
        val stringPattern: PsiElementPattern.Capture<PsiElement> =
            psiElement(PacketDslElementTypes.STRING).withLanguage(PacketDslLanguage)
        registrar.registerReferenceProvider(stringPattern, object : PsiReferenceProvider() {
            override fun getReferencesByElement(element: PsiElement, context: ProcessingContext): Array<PsiReference> {
                return PacketDslReference.onString(element)?.let { arrayOf<PsiReference>(it) } ?: emptyArray()
            }
        })
    }
}

/** Ctrl+B 的兜底处理(某些位置 reference 不在时仍可跳转)。 */
class PacketDslGotoDeclarationHandler : GotoDeclarationHandler {
    override fun getGotoDeclarationTargets(
        sourceElement: PsiElement?,
        offset: Int,
        editor: Editor?,
    ): Array<PsiElement>? {
        if (sourceElement == null) return null
        val file = sourceElement.containingFile as? PacketDslFile ?: return null
        val leaf = file.findElementAt(offset) ?: return null
        val document = file.viewProvider.document ?: return null
        val word = leaf.text
        if (!com.xinchentechnote.packetdsl.core.isValidIdentifier(word)) return null
        val line = document.getLineNumber(leaf.textOffset) + 1
        val target = resolveTarget(file, word, line) ?: return null
        val targetOffset = PacketDslResolver.offsetFor(document, target.line, target.col) ?: return null
        val resolved = PacketDslResolver.elementFor(file, targetOffset) ?: return null
        return arrayOf(resolved)
    }

    override fun getActionText(context: DataContext): String? = null
}
