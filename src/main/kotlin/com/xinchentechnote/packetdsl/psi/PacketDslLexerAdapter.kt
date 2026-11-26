package com.xinchentechnote.packetdsl.psi

import com.intellij.lexer.LexerBase
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType
import com.xinchentechnote.packetdsl.antlr.PacketDslLexer
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.Token

/**
 * ANTLR 生成词法器的 IntelliJ 适配。
 * ANTLR skip 的空白需要补发 WHITE_SPACE token:IntelliJ 契约要求 token 流无间隙。
 * 隐藏通道的行注释保留为 COMMENT token。
 */
class PacketDslLexerAdapter : LexerBase() {
    private val lexer = PacketDslLexer(CharStreams.fromString(""))
    private var buffer: CharSequence = ""
    private var startOffset = 0
    private var endOffset = 0

    private var curType: IElementType? = null
    private var curStart = 0
    private var curEnd = 0
    private var prevEnd = 0
    private var pendingToken: Token? = null

    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) {
        this.buffer = buffer
        this.startOffset = startOffset
        this.endOffset = endOffset
        lexer.setInputStream(CharStreams.fromString(buffer.toString().substring(startOffset, endOffset)))
        prevEnd = startOffset
        pendingToken = null
        fetchNext()
    }

    private fun fetchNext() {
        // 先发上一步因空白间隙暂存的 token
        val pending = pendingToken
        if (pending != null) {
            pendingToken = null
            setToken(pending)
            return
        }
        val t = lexer.nextToken()
        if (t == null || t.type == Token.EOF || t.type == Token.INVALID_TYPE) {
            if (prevEnd < endOffset) {
                setWs(prevEnd, endOffset)
            } else {
                curType = null
            }
            return
        }
        val tStart = startOffset + t.startIndex
        if (tStart > prevEnd) {
            // 有空白间隙: 本次发 WHITE_SPACE,token 暂存到下一次
            pendingToken = t
            setWs(prevEnd, tStart)
            return
        }
        setToken(t)
    }

    private fun setToken(t: Token) {
        curStart = startOffset + t.startIndex
        curEnd = startOffset + t.stopIndex + 1
        curType = PacketDslElementTypes.token(t.type)
        prevEnd = curEnd
    }

    private fun setWs(from: Int, to: Int) {
        curStart = from
        curEnd = to
        curType = TokenType.WHITE_SPACE
        prevEnd = to
    }

    override fun getState(): Int = 0 // 语法无 lexer mode
    override fun getTokenType(): IElementType? = curType
    override fun getTokenStart(): Int = curStart
    override fun getTokenEnd(): Int = curEnd
    override fun advance() = fetchNext()
    override fun getBufferSequence(): CharSequence = buffer
    override fun getBufferEnd(): Int = endOffset
}
