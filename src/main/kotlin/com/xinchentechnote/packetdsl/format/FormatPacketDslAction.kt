package com.xinchentechnote.packetdsl.format

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.openapi.ui.Messages
import com.intellij.openapi.vfs.VirtualFile
import com.xinchentechnote.packetdsl.core.formatDsl
import com.xinchentechnote.packetdsl.core.parsePacketDsl

/** Tools -> fin-proto -> Format Packet DSL(与 VSCode 版 fin-proto:format 命令对应)。 */
class FormatPacketDslAction : AnAction("Format Packet DSL", "按 AST 格式化整个 Packet DSL 文件", null) {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun update(e: AnActionEvent) {
        val file: VirtualFile? = e.getData(CommonDataKeys.VIRTUAL_FILE)
        e.presentation.isEnabled = file?.extension in setOf("pdsl", "dsl")
    }

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val editor = e.getData(CommonDataKeys.EDITOR) ?: return
        val document = editor.document
        val original = document.text
        if (parsePacketDsl(original).syntaxErrors.isNotEmpty()) {
            Messages.showWarningDialog(project, "文件存在语法错误,格式化已跳过(原文保持不变)。", "Format Packet DSL")
            return
        }
        val formatted = formatDsl(original)
        if (formatted == original) return
        WriteCommandAction.runWriteCommandAction(project) {
            document.replaceString(0, document.textLength, formatted)
        }
    }
}
