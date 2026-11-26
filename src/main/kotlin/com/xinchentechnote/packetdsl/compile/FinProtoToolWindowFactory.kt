package com.xinchentechnote.packetdsl.compile

import com.intellij.execution.impl.ConsoleViewImpl
import com.intellij.execution.ui.ConsoleView
import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.openapi.actionSystem.DefaultActionGroup
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.Key
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.ui.content.ContentFactory

/**
 * fin-proto 工具窗口:编译器 CLI 输出控制台。
 */
class FinProtoToolWindowFactory : ToolWindowFactory {
    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val console = ConsoleViewImpl(project, true)
        val toolbarActions = DefaultActionGroup()
        val panel = com.intellij.openapi.ui.SimpleToolWindowPanel(true, false)
        val toolbar = ActionManager.getInstance()
            .createActionToolbar("FinProtoToolWindow", toolbarActions, true)
        toolbar.targetComponent = panel
        panel.setToolbar(toolbar.component)
        panel.setContent(console.component)
        val content = ContentFactory.getInstance().createContent(panel.component, "", true)
        toolWindow.contentManager.addContent(content)
        project.putUserData(CONSOLE_KEY, console)
    }

    companion object {
        val CONSOLE_KEY = Key.create<ConsoleView>("fin.proto.console")

        fun console(project: Project): ConsoleView? = project.getUserData(CONSOLE_KEY)
    }
}
