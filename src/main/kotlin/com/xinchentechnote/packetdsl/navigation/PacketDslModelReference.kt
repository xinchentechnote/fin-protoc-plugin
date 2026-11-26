package com.xinchentechnote.packetdsl.navigation

import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiReference

/**
 * 基于核心模型的合成引用: leaf 为出现处标识符,resolve() 指向定义元素。
 * 由 PacketDslReferencesSearcher 动态创建,不挂在 PSI 上,天然支持跨文件。
 */
class PacketDslModelReference(
    private val leaf: PsiElement,
    private val target: PsiElement,
    word: String,
    rangeInLeaf: TextRange,
) : PsiReference {
    private val myRange = rangeInLeaf

    override fun getElement(): PsiElement = leaf
    override fun getRangeInElement(): TextRange = myRange
    override fun getCanonicalText(): String = leaf.text.substring(myRange.startOffset, myRange.endOffset)
    override fun resolve(): PsiElement? = target

    override fun getVariants(): Array<Any> = emptyArray()

    override fun isSoft(): Boolean = false

    override fun isReferenceTo(element: PsiElement): Boolean {
        val t = target
        return element === t || element === (t as? com.intellij.psi.PsiNameIdentifierOwner)?.nameIdentifier
    }

    override fun handleElementRename(newName: String): PsiElement {
        val node = leaf.node
        if (node is com.intellij.psi.impl.source.tree.LeafElement) {
            node.replaceWithText(
                leaf.text.replaceRange(myRange.startOffset, myRange.endOffset, newName),
            )
        }
        return leaf
    }

    override fun bindToElement(element: PsiElement): PsiElement {
        val newName = (element as? com.intellij.psi.PsiNameIdentifierOwner)?.name ?: return leaf
        return handleElementRename(newName)
    }
}
