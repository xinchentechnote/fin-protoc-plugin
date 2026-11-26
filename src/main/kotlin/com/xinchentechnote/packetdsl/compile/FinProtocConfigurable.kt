package com.xinchentechnote.packetdsl.compile

import com.intellij.openapi.options.Configurable
import com.intellij.ui.components.JBTextField
import com.intellij.util.ui.FormBuilder
import javax.swing.JComponent

/** Settings -> Other Settings -> fin-proto。 */
class FinProtocConfigurable : Configurable {
    private var protocField: JBTextField? = null
    private var outputField: JBTextField? = null

    override fun getDisplayName(): String = "fin-proto"

    override fun createComponent(): JComponent {
        val settings = FinProtocSettings.instance
        protocField = JBTextField(settings.protocPath, 30)
        outputField = JBTextField(settings.outputDir, 30)
        return FormBuilder.createFormBuilder()
            .addLabeledComponent("fin-protoc 可执行文件路径:", protocField!!)
            .addTooltip("默认从 PATH 查找 fin-protoc 编译器")
            .addLabeledComponent("编译产物输出目录:", outputField!!)
            .addTooltip("默认为 DSL 文件同级的 gen 目录")
            .panel
    }

    override fun isModified(): Boolean {
        val settings = FinProtocSettings.instance
        return protocField?.text != settings.protocPath || outputField?.text != settings.outputDir
    }

    override fun apply() {
        val settings = FinProtocSettings.instance
        protocField?.text?.trim()?.let { settings.protocPath = it }
        outputField?.text?.trim()?.let { settings.outputDir = it }
    }

    override fun reset() {
        val settings = FinProtocSettings.instance
        protocField?.text = settings.protocPath
        outputField?.text = settings.outputDir
    }

    override fun disposeUIResources() {
        protocField = null
        outputField = null
    }
}
