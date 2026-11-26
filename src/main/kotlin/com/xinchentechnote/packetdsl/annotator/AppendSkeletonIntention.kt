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
 * 追加 skeleton 的意图(用于 "Unknown field type" / "Unknown match value"):
 * 在文件末尾追加一段文本。
 */
class AppendSkeletonIntention(
    private val skeleton: String,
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
        val docText = document.text
        val prefix = if (docText.endsWith('\n') || docText.isEmpty()) "" else "\n"
        com.intellij.openapi.command.WriteCommandAction.runWriteCommandAction(project) {
            document.insertString(document.textLength, "$prefix$skeleton\n")
        }
    }
}
