package com.xinchentechnote.packetdsl.core

import com.xinchentechnote.packetdsl.antlr.PacketDslLexer
import com.xinchentechnote.packetdsl.antlr.PacketDslParser
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import org.antlr.v4.runtime.Token
import org.antlr.v4.runtime.tree.TerminalNode

/**
 * 基于 AST 的全文/分段格式化,移植自 VSCode 版 PacketDslFormattor。
 * 语法错误时返回原文(ADR-5: 绝不动用户无法解析的代码)。
 */
class PacketDslFormatter(
    private val tokenStream: CommonTokenStream,
) {
    private val lineComments = mutableSetOf<Int>() // 以 tokenIndex 标识

    private fun getHiddenLeft(token: Token?): String {
        if (token == null) return ""
        val hidden = tokenStream.getHiddenTokensToLeft(token.tokenIndex) ?: return ""
        var comment = hidden
            .filter { it.type == PacketDslParser.LINE_COMMENT && it.tokenIndex !in lineComments }
            .onEach { lineComments.add(it.tokenIndex) }
            .joinToString("\n") { it.text }
        if (comment.isNotEmpty()) comment += "\n"
        return comment
    }

    private fun getHiddenRightAtSameLine(token: Token?): String {
        if (token == null) return ""
        val hidden = tokenStream.getHiddenTokensToRight(token.tokenIndex) ?: return ""
        return hidden
            .filter { it.type == PacketDslParser.LINE_COMMENT && it.tokenIndex !in lineComments }
            .mapNotNull { t ->
                if (token.line == t.line) {
                    lineComments.add(t.tokenIndex)
                    t.text
                } else {
                    null
                }
            }.joinToString("")
    }

    fun visitPacket(ctx: PacketDslParser.PacketContext): String {
        val lines = mutableListOf<String>()
        for (child in ctx.children ?: emptyList()) {
            lines.add("\n")
            lines.add("\n")
            when (child) {
                is PacketDslParser.PacketDefinitionContext -> lines.add(visitPacketDefinition(child))
                is PacketDslParser.MetaDataDefinitionContext -> lines.add(visitMetaDataDefinition(child))
                is PacketDslParser.OptionDefinitionContext -> lines.add(visitOptionDefinition(child))
                is TerminalNode -> lines.add(child.text)
            }
        }
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("").trim()
    }

    fun visitPacketDefinition(ctx: PacketDslParser.PacketDefinitionContext): String {
        val lines = mutableListOf<String>()
        lines.add(getHiddenLeft(ctx.start))
        if (ctx.ROOT() != null) lines.add("root ")
        lines.add("packet ${ctx.IDENTIFIER()?.text} {\n")
        for (fieldWithAttribute in ctx.fieldDefinitionWithAttribute() ?: emptyList()) {
            val fwas = fieldWithAttribute.fieldAttribute()
            if (fwas.isNotEmpty()) {
                lines.add(formatFieldWithAttribute(fwas))
            }
            when (val field = fieldWithAttribute.fieldDefinition()) {
                is PacketDslParser.MetaFieldContext -> lines.add(indent4ln(visitMetaField(field)))
                is PacketDslParser.ObjectFieldContext -> lines.add(indent4ln(visitObjectField(field)))
                is PacketDslParser.InerObjectFieldContext -> lines.add(indent4ln(visitInerObjectField(field)))
                is PacketDslParser.LengthFieldContext -> lines.add(indent4ln(visitLengthField(field)))
                is PacketDslParser.CheckSumFieldContext -> lines.add(indent4ln(visitCheckSumField(field)))
                is PacketDslParser.MatchFieldContext -> lines.add(indent4ln(visitMatchField(field)))
            }
        }
        lines.add("}")
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("")
    }

    private fun formatFieldWithAttribute(fwas: List<PacketDslParser.FieldAttributeContext>): String {
        val lines = mutableListOf<String>()
        for (fwa in fwas) {
            fwa.lengthOfAttribute()?.let { lines.add(indent4ln("@lengthOf(${it.from?.text})")) }
            fwa.calculatedFromAttribute()?.let { lines.add(indent4ln("@calculatedFrom(${it.from?.text})")) }
            fwa.paddingAttribute()?.let { lines.add(indent4ln("${it.PADDING_ATTR().text}(${it.padding?.text})")) }
            fwa.tagAttribute()?.let { lines.add(indent4ln("@tag(${it.DIGITS()?.text})")) }
        }
        return lines.joinToString("")
    }

    fun visitLengthField(ctx: PacketDslParser.LengthFieldContext): String {
        val lfd = ctx.lengthFieldDeclaration()
        val desc = lfd.STRING_LITERAL()?.let { " ${it.text}" } ?: ""
        val type = lfd.type()?.let { "${it.text} " } ?: ""
        return "$type${lfd.name.text} @lengthOf(${lfd.lengthOfAttribute().from?.text})$desc,"
    }

    fun visitCheckSumField(ctx: PacketDslParser.CheckSumFieldContext): String {
        val cfd = ctx.checkSumFieldDeclaration()
        val desc = cfd.STRING_LITERAL()?.let { " ${it.text}" } ?: ""
        val type = cfd.type()?.let { "${it.text} " } ?: ""
        return "$type${cfd.name.text} @calculatedFrom(${cfd.calculatedFromAttribute().from?.text})$desc,"
    }

    fun visitOptionDefinition(ctx: PacketDslParser.OptionDefinitionContext): String {
        val lines = mutableListOf<String>()
        lines.add(getHiddenLeft(ctx.start))
        lines.add("options {\n")
        for (decl in ctx.optionDeclaration() ?: emptyList()) {
            lines.add("    ${visitOptionDeclaration(decl)}\n")
        }
        lines.add("}")
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("")
    }

    fun visitOptionDeclaration(ctx: PacketDslParser.OptionDeclarationContext): String {
        val name = ctx.IDENTIFIER().text
        val value = ctx.value().text
        val semicolon = if (ctx.SEMICOLON() != null) ";" else ""
        return "$name = $value$semicolon"
    }

    fun visitMetaDataDefinition(ctx: PacketDslParser.MetaDataDefinitionContext): String {
        val lines = mutableListOf<String>()
        lines.add(getHiddenLeft(ctx.start))
        lines.add("MetaData ${ctx.IDENTIFIER()?.text} {\n")
        for (decl in ctx.metaDataDeclaration() ?: emptyList()) {
            lines.add("    " + visitMetaDataDeclaration(decl) + "\n")
        }
        for (ref in ctx.refMetaDataDeclaration() ?: emptyList()) {
            lines.add("    " + visitRefMetaDataDeclaration(ref) + "\n")
        }
        lines.add("}")
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("")
    }

    fun visitMetaDataDeclaration(ctx: PacketDslParser.MetaDataDeclarationContext): String {
        var formatted = ""
        ctx.type()?.let { formatted += "${it.text} " }
        formatted += ctx.name.text
        ctx.STRING_LITERAL()?.let { formatted += " ${it.text}" }
        formatted += ","
        val lineComment = getHiddenRightAtSameLine(ctx.stop)
        return "$formatted${lineComment}"
    }

    fun visitRefMetaDataDeclaration(ctx: PacketDslParser.RefMetaDataDeclarationContext): String {
        var formatted = "${ctx.typ.text} ${ctx.name.text}"
        ctx.STRING_LITERAL()?.let { formatted += " ${it.text}" }
        formatted += ","
        val lineComment = getHiddenRightAtSameLine(ctx.stop)
        return "$formatted${lineComment}"
    }

    fun visitMetaField(ctx: PacketDslParser.MetaFieldContext): String {
        val lines = mutableListOf<String>()
        lines.add(getHiddenLeft(ctx.start))
        val repeat = if (ctx.REPEAT() != null) "repeat " else ""
        lines.add(repeat + visitMetaDataDeclaration(ctx.metaDataDeclaration()))
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("")
    }

    fun visitObjectField(ctx: PacketDslParser.ObjectFieldContext): String {
        val lines = mutableListOf<String>()
        lines.add(getHiddenLeft(ctx.start))
        val repeat = if (ctx.REPEAT() != null) "repeat " else ""
        lines.add("$repeat${ctx.ftype.text} ${ctx.fname?.text ?: ""}${ctx.COMMA()?.text ?: ""}")
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("")
    }

    fun visitInerObjectField(ctx: PacketDslParser.InerObjectFieldContext): String {
        val lines = mutableListOf<String>()
        lines.add(getHiddenLeft(ctx.start))
        if (ctx.REPEAT() != null) lines.add("repeat ")
        lines.add("${ctx.inerObjectDeclaration().IDENTIFIER()?.text} {\n")
        for (fd in ctx.inerObjectDeclaration().fieldDefinition() ?: emptyList()) {
            lines.add(indent4ln(visit(fd)))
        }
        lines.add("},")
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("")
    }

    fun visitMatchField(ctx: PacketDslParser.MatchFieldContext): String =
        visitMatchFieldDeclaration(ctx.matchFieldDeclaration()) + ","

    fun visitMatchFieldDeclaration(ctx: PacketDslParser.MatchFieldDeclarationContext): String {
        val lines = mutableListOf<String>()
        lines.add(getHiddenLeft(ctx.start))
        lines.add("match ${ctx.matchKey.text} as ${ctx.matchName.text} {\n")
        for (pair in ctx.matchPair() ?: emptyList()) {
            val leftHidden = getHiddenLeft(pair.start).trim()
            if (leftHidden.isNotEmpty()) lines.add(indent4ln(leftHidden))
            val key = when {
                pair.DIGITS() != null -> pair.DIGITS()?.text ?: ""
                pair.STRING() != null -> pair.STRING()?.text ?: ""
                pair.list() != null -> {
                    val items = mutableListOf<String>()
                    for (num in pair.list()!!.DIGITS()) items.add(num.text)
                    for (num in pair.list()!!.STRING()) items.add(num.text)
                    formatStringList(items, 5)
                }
                else -> ""
            }
            val value = pair.IDENTIFIER()?.text ?: ""
            lines.add(indent4ln("$key : $value${if (pair.COMMA() != null) "," else ""}"))
            val rightHidden = getHiddenRightAtSameLine(pair.stop).trim()
            if (rightHidden.isNotEmpty()) lines.add(indent4ln(rightHidden))
        }
        lines.add("}")
        lines.add(getHiddenRightAtSameLine(ctx.stop))
        return lines.joinToString("")
    }

    fun visit(node: org.antlr.v4.runtime.tree.ParseTree): String = when (node) {
        is PacketDslParser.MetaFieldContext -> visitMetaField(node)
        is PacketDslParser.ObjectFieldContext -> visitObjectField(node)
        is PacketDslParser.InerObjectFieldContext -> visitInerObjectField(node)
        is PacketDslParser.LengthFieldContext -> visitLengthField(node)
        is PacketDslParser.CheckSumFieldContext -> visitCheckSumField(node)
        is PacketDslParser.MatchFieldContext -> visitMatchField(node)
        else -> ""
    }
}

private fun formatStringList(values: List<String>, itemsPerLine: Int): String {
    if (values.size <= itemsPerLine) {
        return "[${values.joinToString(", ")}]"
    }
    val result = StringBuilder()
    for ((idx, value) in values.withIndex()) {
        if (idx != 0 && idx % itemsPerLine == 0) {
            result.append('\n')
        }
        result.append(value)
        if (idx != values.size - 1) {
            result.append(',')
            if ((idx + 1) % itemsPerLine != 0) {
                result.append(' ')
            }
        }
    }
    return "[\n${indent4(result.toString())}]"
}

private fun indent4ln(value: String): String = indent4(value) + "\n"

private fun indent4(value: String): String {
    val indent = " ".repeat(4)
    return value.split("\n").joinToString("\n") { indent + it }
}

fun parseForFormat(dsl: String): Pair<PacketDslParser.PacketContext, CommonTokenStream>? {
    val inputStream = CharStreams.fromString(dsl)
    val lexer = PacketDslLexer(inputStream)
    val tokenStream = CommonTokenStream(lexer)
    val parser = PacketDslParser(tokenStream)
    parser.removeErrorListeners()
    val collector = SyntaxErrorCollector()
    parser.addErrorListener(collector)
    val tree = parser.packet()
    if (collector.errors.isNotEmpty()) {
        return null
    }
    return tree to tokenStream
}

/** 全文格式化;语法错误时返回原文。 */
fun formatDsl(dsl: String): String {
    val (tree, tokenStream) = parseForFormat(dsl) ?: return dsl
    val formatter = PacketDslFormatter(tokenStream)
    return formatter.visitPacket(tree)
}

class FormatSegment(
    /** 顶层元素的起始字符偏移 */
    val startOffset: Int,
    /** 元素最后一个字符之后的偏移 */
    val endOffset: Int,
    val text: String,
)

/**
 * 只格式化与给定 0-based 行区间相交的顶层元素(packet / MetaData / options)。
 * 语法错误时返回空列表。
 */
fun formatDslSegments(dsl: String, fromLine: Int, toLine: Int): List<FormatSegment> {
    val (tree, tokenStream) = parseForFormat(dsl) ?: return emptyList()
    val formatter = PacketDslFormatter(tokenStream)
    val segments = mutableListOf<FormatSegment>()
    for (child in tree.children ?: emptyList()) {
        val (text, start, stop) = when (child) {
            is PacketDslParser.PacketDefinitionContext ->
                Triple(formatter.visitPacketDefinition(child), child.start, child.stop)
            is PacketDslParser.MetaDataDefinitionContext ->
                Triple(formatter.visitMetaDataDefinition(child), child.start, child.stop)
            is PacketDslParser.OptionDefinitionContext ->
                Triple(formatter.visitOptionDefinition(child), child.start, child.stop)
            else -> continue
        }
        if (stop == null) continue
        val startLine = start.line - 1
        val endLine = stop.line - 1
        if (endLine < fromLine || startLine > toLine) continue
        segments.add(FormatSegment(start.startIndex, stop.stopIndex + 1, text))
    }
    return segments
}
