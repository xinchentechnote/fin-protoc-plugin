package com.xinchentechnote.packetdsl.highlight

import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.openapi.options.colors.AttributesDescriptor
import com.intellij.openapi.options.colors.ColorDescriptor
import com.intellij.openapi.options.colors.ColorSettingsPage
import com.xinchentechnote.packetdsl.PacketDslIcons
import javax.swing.Icon

private val DESCRIPTORS: Map<String, TextAttributesKey> = mapOf(
    "关键字" to PacketDslHighlighting.KEYWORD,
    "类型" to PacketDslHighlighting.TYPE,
    "数字" to PacketDslHighlighting.NUMBER,
    "字符串" to PacketDslHighlighting.STRING,
    "字段描述(``)" to PacketDslHighlighting.DESCRIPTION,
    "行注释" to PacketDslHighlighting.LINE_COMMENT,
    "属性标注(@)" to PacketDslHighlighting.ANNOTATION,
    "花括号" to PacketDslHighlighting.BRACES,
    "方括号" to PacketDslHighlighting.BRACKETS,
    "操作符" to PacketDslHighlighting.OPERATION,
    "非法字符" to PacketDslHighlighting.BAD_CHAR,
)

private const val DEMO_TEXT = """
// 报文描述示例
options {
    LittleEndian = false;
    JavaPackage = "com.finproto.demo";
}

// 复合类型定义
MetaData Header {
    uint32 BodyLength `消息体长度`,
    char[20] SenderCompID `发送方代码`,
}

// 报文定义
root packet SzseBinary {
    Header header,
    uint16 MsgType `消息类型`,
    match MsgType as Dispatch {
        101 : Logon,
        102 : Heartbeat,
    }
    uint16 BodyLength @lengthOf(Body) `长度字段`,
    uint32 CheckSum @calculatedFrom("Body,MsgType") `校验和`,
    repeat NewOrder orders,
    zchar[32] remark `备注`,
}
"""

class PacketDslColorSettingsPage : ColorSettingsPage {
    override fun getDisplayName(): String = "Packet DSL"
    override fun getIcon(): Icon = PacketDslIcons.FILE
    override fun getAttributeDescriptors(): Array<AttributesDescriptor> =
        DESCRIPTORS.map { AttributesDescriptor(it.key, it.value) }.toTypedArray()

    override fun getColorDescriptors(): Array<ColorDescriptor> = ColorDescriptor.EMPTY_ARRAY

    override fun getHighlighter(): SyntaxHighlighter = PacketDslSyntaxHighlighter()

    override fun getDemoText(): String = DEMO_TEXT.trimIndent()

    override fun getAdditionalHighlightingTagToDescriptorMap(): MutableMap<String, TextAttributesKey>? = null
}
