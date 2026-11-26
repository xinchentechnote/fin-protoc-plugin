package com.xinchentechnote.packetdsl.highlight

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.HighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.tree.IElementType
import com.xinchentechnote.packetdsl.psi.PacketDslElementTypes
import com.xinchentechnote.packetdsl.psi.PacketDslLexerAdapter

object PacketDslHighlighting {
    private fun key(outer: String, fallback: TextAttributesKey) =
        TextAttributesKey.createTextAttributesKey(outer, fallback)

    val KEYWORD = key("PDSL_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD)
    val TYPE = key("PDSL_TYPE_KEYWORD", DefaultLanguageHighlighterColors.PREDEFINED_SYMBOL)
    val NUMBER = key("PDSL_NUMBER", DefaultLanguageHighlighterColors.NUMBER)
    val STRING = key("PDSL_STRING", DefaultLanguageHighlighterColors.STRING)
    val DESCRIPTION = key("PDSL_DESCRIPTION", DefaultLanguageHighlighterColors.PARAMETER)
    val LINE_COMMENT = key("PDSL_LINE_COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT)
    val ANNOTATION = key("PDSL_ANNOTATION", DefaultLanguageHighlighterColors.METADATA)
    val BRACES = key("PDSL_BRACES", DefaultLanguageHighlighterColors.BRACES)
    val BRACKETS = key("PDSL_BRACKETS", DefaultLanguageHighlighterColors.BRACKETS)
    val OPERATION = key("PDSL_OPERATION", DefaultLanguageHighlighterColors.OPERATION_SIGN)

    val BAD_CHAR = key("PDSL_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER)
}

class PacketDslSyntaxHighlighter : SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = PacketDslLexerAdapter()

    override fun getTokenHighlights(tokenType: IElementType?): Array<TextAttributesKey> {
        if (tokenType == null) return emptyArray()
        val key = when (tokenType) {
            in PacketDslElementTypes.KEYWORD_TOKENS -> PacketDslHighlighting.KEYWORD
            in PacketDslElementTypes.TYPE_TOKENS -> PacketDslHighlighting.TYPE
            in PacketDslElementTypes.ANNOTATION_TOKENS -> PacketDslHighlighting.ANNOTATION
            in PacketDslElementTypes.COMMENTS -> PacketDslHighlighting.LINE_COMMENT
            in PacketDslElementTypes.STRINGS -> when (tokenType) {
                PacketDslElementTypes.STRING_LITERAL -> PacketDslHighlighting.DESCRIPTION
                else -> PacketDslHighlighting.STRING
            }
            PacketDslElementTypes.DIGITS -> PacketDslHighlighting.NUMBER
            PacketDslElementTypes.LBRACE, PacketDslElementTypes.RBRACE -> PacketDslHighlighting.BRACES
            PacketDslElementTypes.LBRACKET, PacketDslElementTypes.RBRACKET -> PacketDslHighlighting.BRACKETS
            PacketDslElementTypes.EQ, PacketDslElementTypes.COLON, PacketDslElementTypes.COMMA, PacketDslElementTypes.SEMICOLON ->
                PacketDslHighlighting.OPERATION
            else -> return emptyArray()
        }
        return pack(key)
    }
}

class PacketDslSyntaxHighlighterFactory : com.intellij.openapi.fileTypes.SyntaxHighlighterFactory() {
    override fun getSyntaxHighlighter(project: com.intellij.openapi.project.Project?, virtualFile: com.intellij.openapi.vfs.VirtualFile?): SyntaxHighlighter =
        PacketDslSyntaxHighlighter()
}
