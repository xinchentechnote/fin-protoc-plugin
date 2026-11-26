package com.xinchentechnote.packetdsl.compile

import com.intellij.execution.ui.ConsoleView
import com.intellij.execution.ui.ConsoleViewContentType
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.editor.markup.EffectType
import com.intellij.openapi.editor.markup.HighlighterLayer
import com.intellij.openapi.editor.markup.HighlighterTargetArea
import com.intellij.openapi.editor.markup.RangeHighlighter
import com.intellij.openapi.editor.markup.TextAttributes
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.progress.ProgressIndicator
import com.intellij.openapi.progress.Task
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.Messages
import com.intellij.openapi.ui.popup.JBPopupFactory
import com.intellij.openapi.util.Key
import com.intellij.openapi.wm.ToolWindowManager
import com.intellij.ui.JBColor
import java.nio.file.Paths
import javax.swing.ListSelectionModel

/**
 * 编译当前 DSL 文件(与 VSCode 版 fin-proto:compile 命令对应):
 * 调用 fin-protoc CLI 生成多语言代码,错误输出解析后在编辑器中定位。
 */
class CompilePacketDslAction : AnAction("Compile Packet DSL", "使用 fin-protoc 编译当前 DSL 文件", null) {

    private data class Target(val label: String, val flag: String, val dir: String)

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun update(e: AnActionEvent) {
        val file: com.intellij.openapi.vfs.VirtualFile? = e.getData(CommonDataKeys.VIRTUAL_FILE)
        e.presentation.isEnabled = file?.extension in setOf("pdsl", "dsl")
    }

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val file = e.getData(CommonDataKeys.VIRTUAL_FILE) ?: return
        if (file.extension !in setOf("pdsl", "dsl")) return
        val targets = listOf(
            Target("Go", "-g", "go"),
            Target("Java", "-j", "java"),
            Target("Rust", "-r", "rust"),
            Target("Lua", "-l", "lua"),
            Target("Python", "-p", "python"),
            Target("C++", "-c", "cpp"),
        )
        val chooser = JBPopupFactory.getInstance().createPopupChooserBuilder(targets)
            .setTitle("选择编译目标语言")
            .setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION)
            .setItemsChosenCallback { chosen: Set<Target> -> if (chosen.isNotEmpty()) compile(project, file, chosen.toList()) }
            .createPopup()
        val editor = e.getData(CommonDataKeys.EDITOR)
        if (editor != null) {
            chooser.showInBestPositionFor(editor)
        } else {
            chooser.showInFocusCenter()
        }
    }

    private fun compile(project: Project, file: com.intellij.openapi.vfs.VirtualFile, targets: List<Target>) {
        // 保存文档保证磁盘内容最新
        FileDocumentManager.getInstance().saveAllDocuments()
        val settings = FinProtocSettings.instance
        val binary = settings.protocPath.ifBlank { "fin-protoc" }
        val configuredOut = settings.outputDir.trim()
        val outDir = if (configuredOut.isNotEmpty()) configuredOut
        else Paths.get(file.parent.path, "gen").toString()

        val args = mutableListOf(binary, "compile", "-f", file.path)
        for (t in targets) {
            val dir = Paths.get(outDir, t.dir).toFile()
            dir.mkdirs()
            args.add(t.flag)
            args.add(dir.path)
        }
        val commandLine = args.toList()

        // 打开工具窗口控制台
        ToolWindowManager.getInstance(project).getToolWindow("fin-proto")?.activate(null)

        object : Task.Backgroundable(project, "fin-proto 编译中...", true) {
            private var output: String = ""
            private var exitCode: Int = -1

            override fun run(indicator: ProgressIndicator) {
                output = try {
                    val process = ProcessBuilder(commandLine).redirectErrorStream(true).start()
                    val sb = StringBuilder()
                    process.inputStream.bufferedReader().forEachLine { line -> sb.appendLine(line) }
                    exitCode = process.waitFor()
                    sb.toString()
                } catch (err: Exception) {
                    exitCode = -1
                    err.toString()
                }
            }

            override fun onSuccess() {
                ApplicationManager.getApplication().invokeLater {
                    printConsole(project, "> ${commandLine.joinToString(" ")}")
                    if (output.isNotBlank()) printConsole(project, output)
                    if (exitCode == 0) {
                        Messages.showInfoMessage(
                            project,
                            "编译成功: ${targets.joinToString(", ") { it.label }} → $outDir",
                            "Compile Packet DSL",
                        )
                    } else {
                        markErrors(project, output)
                        Messages.showErrorDialog(
                            project,
                            "编译失败 (exit $exitCode),详情见 fin-proto 工具窗口。",
                            "Compile Packet DSL",
                        )
                    }
                }
            }
        }.queue()
    }

    private fun printConsole(project: Project, text: String) {
        val console: ConsoleView = FinProtoToolWindowFactory.console(project) ?: return
        val contentType = if (text.startsWith(">")) ConsoleViewContentType.SYSTEM_OUTPUT else ConsoleViewContentType.NORMAL_OUTPUT
        console.print(text + if (text.endsWith("\n")) "" else "\n", contentType)
    }

    private fun markErrors(project: Project, output: String) {
        val errors = com.xinchentechnote.packetdsl.core.parseCompileErrors(output)
        if (errors.isEmpty()) return
        ApplicationManager.getApplication().invokeLater {
            val editor: Editor = FileEditorManager.getInstance(project).selectedTextEditor ?: return@invokeLater
            val document = editor.document
            // 清理上一次的高亮
            for (h in project.getUserData(ERROR_HIGHLIGHTERS_KEY) ?: emptyList()) {
                editor.markupModel.removeHighlighter(h)
            }
            val highlighters = mutableListOf<RangeHighlighter>()
            val wave = TextAttributes().apply {
                effectType = EffectType.WAVE_UNDERSCORE
                effectColor = JBColor.RED
            }
            for (err in errors) {
                val line = (err.line - 1).coerceIn(0, document.lineCount - 1)
                val lineStart = document.getLineStartOffset(line)
                val lineEnd = document.getLineEndOffset(line)
                val col = (err.col - 1).coerceIn(0, (lineEnd - lineStart).coerceAtLeast(0))
                val highlighter = editor.markupModel.addRangeHighlighter(
                    lineStart + col,
                    (lineStart + col + 1).coerceAtMost(lineEnd),
                    HighlighterLayer.ERROR + 1,
                    wave,
                    HighlighterTargetArea.EXACT_RANGE,
                )
                highlighter.setErrorStripeTooltip(err.msg)
                highlighters.add(highlighter)
            }
            project.putUserData(ERROR_HIGHLIGHTERS_KEY, highlighters)
            // 跳到第一个错误
            val first = errors.first()
            val line = (first.line - 1).coerceIn(0, document.lineCount - 1)
            editor.caretModel.moveToOffset(document.getLineStartOffset(line))
        }
    }

    companion object {
        val ERROR_HIGHLIGHTERS_KEY = Key.create<MutableList<RangeHighlighter>>("fin.proto.error.highlighters")
    }
}
