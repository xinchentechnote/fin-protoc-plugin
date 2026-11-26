package com.xinchentechnote.packetdsl.annotator

import com.intellij.codeInsight.intention.IntentionAction
import com.intellij.codeInspection.util.IntentionFamilyName
import com.intellij.codeInspection.util.IntentionName
import com.intellij.openapi.editor.Document
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiDocumentManager
import com.intellij.psi.PsiFile

/**
 * 通用意图: 对文档 [startLine]/[startCol] (0-based 行/列) 到 [endLine]/[endCol] 的区间
 * 应用一次文本替换(用于快速修复的插入/替换)。
 */
class TextEditIntention(
    private val startLine: Int,
    private val startCol: Int,
    private val endLine: Int,
    private val endCol: Int,
    private val newText: String,
    @param:IntentionName private val text: String,
) : IntentionAction {
    override fun startInWriteAction(): Boolean = true

    @Suppress("UnstableApiUsage")
    override fun getFamilyName(): String = "fin-proto"

    @Suppress("UnstableApiUsage")
    override fun getText(): String = text

    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean = file != null

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val document: Document = PsiDocumentManager.getInstance(project).getDocument(file ?: return) ?: return
        if (startLine >= document.lineCount || endLine >= document.lineCount) return
        val docText = document.text
        val start = (docText.lines().take(startLine).sumOf { it.length + 1 } + startCol).coerceAtMost(docText.length)
        val end = (docText.lines().take(endLine).sumOf { it.length + 1 } + endCol).coerceAtMost(docText.length)
        com.intellij.openapi.command.WriteCommandAction.runWriteCommandAction(project) {
            document.replaceString(start.coerceAtMost(end), end, newText)
        }
    }
}
