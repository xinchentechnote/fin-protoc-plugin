package com.xinchentechnote.packetdsl.psi

import com.intellij.psi.tree.IElementType
import com.xinchentechnote.packetdsl.PacketDslLanguage
import com.xinchentechnote.packetdsl.antlr.PacketDslLexer
import com.xinchentechnote.packetdsl.antlr.PacketDslParser
import org.antlr.v4.runtime.Token

/** ANTLR token / 规则到 IntelliJ 元素类型的映射。 */
object PacketDslElementTypes {
    private val vocabulary = PacketDslLexer.VOCABULARY

    /** ANTLR token type(int) -> IElementType */
    val TOKENS: Map<Int, IElementType> = buildMap {
        for (t in 0..vocabulary.maxTokenType) {
            val name = vocabulary.getSymbolicName(t) ?: vocabulary.getDisplayName(t) ?: "T$t"
            put(t, IElementType("PDSL_${name.replace(' ', '_')}", PacketDslLanguage))
        }
    }

    /** ANTLR rule index -> IElementType */
    val RULES: Array<IElementType> = Array(PacketDslParser.ruleNames.size) { i ->
        IElementType("PDSL_RULE_${PacketDslParser.ruleNames[i]}", PacketDslLanguage)
    }

    fun token(antlrType: Int): IElementType = TOKENS[antlrType] ?: TOKENS.getValue(Token.INVALID_TYPE)

    fun rule(ruleIndex: Int): IElementType? = RULES.getOrNull(ruleIndex)

    fun ruleByName(name: String): IElementType? = PacketDslParser.ruleNames.indexOf(name).takeIf { it >= 0 }?.let { RULES[it] }

    // 常用 token(供高亮/括号匹配/注释器使用)
    val IDENTIFIER = token(PacketDslLexer.IDENTIFIER)
    val DIGITS = token(PacketDslLexer.DIGITS)
    val STRING = token(PacketDslLexer.STRING)
    val STRING_LITERAL = token(PacketDslLexer.STRING_LITERAL)
    val PADDING_CHAR = token(PacketDslLexer.PADDING_CHAR)
    val LINE_COMMENT = token(PacketDslLexer.LINE_COMMENT)
    val LBRACE = token(PacketDslLexer.T__1) // '{'
    val RBRACE = token(PacketDslLexer.T__2) // '}'
    val LBRACKET = token(PacketDslLexer.T__17) // '['
    val RBRACKET = token(PacketDslLexer.T__12) // ']'
    val COLON = token(PacketDslLexer.COLON)
    val COMMA = token(PacketDslLexer.COMMA)
    val SEMICOLON = token(PacketDslLexer.SEMICOLON)
    val EQ = token(PacketDslLexer.T__3) // '='

    val KEYWORD_TOKENS: Set<IElementType> = setOf(
        token(PacketDslLexer.ROOT), token(PacketDslLexer.PACKET), token(PacketDslLexer.REPEAT),
        token(PacketDslLexer.METADATA), token(PacketDslLexer.MATCH), token(PacketDslLexer.T__0), // options
        token(PacketDslLexer.T__16), // as
        token(PacketDslLexer.T__9), token(PacketDslLexer.T__10), // true false
    )

    val TYPE_TOKENS: Set<IElementType> = setOf(
        token(PacketDslLexer.CHAR),
        token(PacketDslLexer.UINT8), token(PacketDslLexer.UINT16), token(PacketDslLexer.UINT32), token(PacketDslLexer.UINT64),
        token(PacketDslLexer.INT8), token(PacketDslLexer.INT16), token(PacketDslLexer.INT32), token(PacketDslLexer.INT64),
        token(PacketDslLexer.FLOAT32), token(PacketDslLexer.FLOAT64),
        token(PacketDslLexer.T__11), token(PacketDslLexer.T__12), token(PacketDslLexer.T__13), // char[ ] zchar[
        token(PacketDslLexer.T__14), // string
        token(PacketDslLexer.T__15), // char[]
    )

    val ANNOTATION_TOKENS: Set<IElementType> = setOf(
        token(PacketDslLexer.T__4), // '@calculatedFrom('
        token(PacketDslLexer.T__6), // '@lengthOf('
        token(PacketDslLexer.T__8), // '@tag('
        token(PacketDslLexer.PADDING_ATTR), // '@leftPad' / '@rightPad'
    )

    val COMMENTS: Set<IElementType> = setOf(LINE_COMMENT)
    val STRINGS: Set<IElementType> = setOf(STRING, STRING_LITERAL, PADDING_CHAR)
}
