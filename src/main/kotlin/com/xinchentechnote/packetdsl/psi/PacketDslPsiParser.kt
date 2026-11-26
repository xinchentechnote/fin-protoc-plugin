package com.xinchentechnote.packetdsl.psi

import com.intellij.lang.ASTNode
import com.intellij.lang.PsiBuilder
import com.intellij.lang.PsiParser
import com.intellij.psi.tree.IElementType
import com.xinchentechnote.packetdsl.antlr.PacketDslLexer
import com.xinchentechnote.packetdsl.antlr.PacketDslParser
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import org.antlr.v4.runtime.ParserRuleContext
import org.antlr.v4.runtime.tree.ErrorNode
import org.antlr.v4.runtime.tree.TerminalNode

/**
 * 两阶段解析: 先用 ANTLR 完整解析出语法树,再按树形驱动 PsiBuilder 构建 PSI。
 * 两个 token 流来自同一词法器,天然 1:1 对齐(隐藏通道注释由 PsiBuilder 侧插入当前上下文)。
 */
class PacketDslPsiParser : PsiParser {
    override fun parse(root: IElementType, builder: PsiBuilder): ASTNode {
        val lexer = PacketDslLexer(CharStreams.fromString(builder.originalText.toString()))
        val tokens = CommonTokenStream(lexer)
        val parser = PacketDslParser(tokens)
        parser.removeErrorListeners() // 错误以 PSI error element / 外部诊断呈现
        val tree = parser.packet()
        val rootMarker = builder.mark()
        emit(tree, builder)
        rootMarker.done(root)
        return builder.treeBuilt
    }

    private fun emit(ctx: ParserRuleContext, builder: PsiBuilder) {
        val marker = builder.mark()
        for (i in 0 until ctx.childCount) {
            when (val child = ctx.getChild(i)) {
                is ParserRuleContext -> emit(child, builder)
                is ErrorNode -> emitTerminal(child, builder, error = true)
                is TerminalNode -> emitTerminal(child, builder, error = false)
            }
        }
        marker.done(PacketDslElementTypes.rule(ctx.ruleIndex) ?: builder.tokenType ?: PACKET_ROOT)
    }

    private fun emitTerminal(node: TerminalNode, builder: PsiBuilder, error: Boolean) {
        val symbol = node.symbol
        if (symbol == null || symbol.startIndex < 0) {
            // ANTLR 错误恢复合成的缺失 token
            builder.error("missing ${node.text}")
            return
        }
        // 对齐到目标 token(跳过 ANTLR 树之外的输入,理论上不发生)
        while (!builder.eof() && builder.currentOffset < symbol.startIndex) {
            builder.error("unexpected token '${builder.tokenText}'")
            builder.advanceLexer()
        }
        if (builder.eof() || builder.currentOffset != symbol.startIndex) {
            builder.error("expected '${node.text}'")
            return
        }
        builder.advanceLexer()
        if (error) {
            builder.error("syntax error")
        }
    }

    companion object {
        private val PACKET_ROOT = IElementType("PDSL_RULE_packet", com.xinchentechnote.packetdsl.PacketDslLanguage)
    }
}
