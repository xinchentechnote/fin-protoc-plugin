package com.xinchentechnote.packetdsl.editor

import com.intellij.lang.ASTNode
import com.intellij.lang.folding.FoldingBuilderEx
import com.intellij.lang.folding.FoldingDescriptor
import com.intellij.openapi.editor.Document
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.xinchentechnote.packetdsl.psi.PacketDslElementTypes

/** 基于花括号配对的折叠(packet / MetaData / match / 内嵌对象)。 */
class PacketDslFoldingBuilder : FoldingBuilderEx(), DumbAware {
    override fun buildFoldRegions(root: PsiElement, document: Document, quick: Boolean): Array<FoldingDescriptor> {
        val descriptors = mutableListOf<FoldingDescriptor>()
        var current: ASTNode? = root.node
        val open = mutableListOf<ASTNode>()
        while (current != null) {
            when (current.elementType) {
                PacketDslElementTypes.LBRACE -> open.add(current)
                PacketDslElementTypes.RBRACE -> {
                    val l = open.removeLastOrNull()
                    if (l != null) {
                        val range = TextRange(l.startOffset, current.startOffset + current.textLength)
                        if (range.length > 1) {
                            descriptors.add(FoldingDescriptor(l.psi, range))
                        }
                    }
                }
            }
            current = current.treeNext
        }
        return descriptors.toTypedArray()
    }

    override fun getPlaceholderText(node: ASTNode): String = "{...}"

    override fun isCollapsedByDefault(node: ASTNode): Boolean = false
}
