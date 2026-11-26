package com.xinchentechnote.packetdsl

import com.intellij.openapi.fileTypes.LanguageFileType

object PacketDslFileType : LanguageFileType(PacketDslLanguage) {
    override fun getName() = "Packet DSL"
    override fun getDescription() = "Packet DSL 协议描述语言文件 (pdsl / dsl)"
    override fun getDefaultExtension() = "pdsl"
    override fun getIcon() = PacketDslIcons.FILE
}
