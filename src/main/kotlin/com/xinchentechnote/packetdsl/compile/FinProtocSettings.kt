package com.xinchentechnote.packetdsl.compile

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage

/** fin-protoc 编译器相关设置(与 VSCode 版 finProto.protocPath / finProto.outputDir 对应)。 */
@State(name = "FinProtoSettings", storages = [Storage("fin-proto.xml")])
class FinProtocSettings : PersistentStateComponent<FinProtocSettings.State> {
    class State {
        @JvmField
        var protocPath: String = "fin-protoc"

        @JvmField
        var outputDir: String = ""
    }

    private var state = State()

    var protocPath: String
        get() = state.protocPath
        set(value) {
            state.protocPath = value
        }

    var outputDir: String
        get() = state.outputDir
        set(value) {
            state.outputDir = value
        }

    override fun getState(): State = state

    override fun loadState(state: State) {
        this.state = state
    }

    companion object {
        val instance: FinProtocSettings
            get() = ApplicationManager.getApplication().getService(FinProtocSettings::class.java)
    }
}
