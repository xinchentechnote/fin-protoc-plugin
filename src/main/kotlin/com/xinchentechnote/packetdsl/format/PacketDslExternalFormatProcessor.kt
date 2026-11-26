package com.xinchentechnote.packetdsl.format

import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiFile
import com.intellij.psi.codeStyle.ExternalFormatProcessor
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.core.formatDslSegments

/**
 * Reformat Code / 格式化集成:把 VSCode 版 AST 格式化器接入平台。
 * 语法错误时保持原文不变(ADR-5)。
 */
class PacketDslExternalFormatProcessor : ExternalFormatProcessor {
    override fun activeForFile(source: PsiFile): Boolean = source is PacketDslFile

    override fun getId(): String = "PacketDslAntlrFormatter"

    override fun format(
        source: PsiFile,
        range: TextRange,
        canChangeWhiteSpacesOnly: Boolean,
        quick: Boolean,
        processSliceText: Boolean,
        group: Int,
    ): TextRange {
        val document = source.viewProvider.document ?: return range
        if (canChangeWhiteSpacesOnly) return range
        val text = document.text
        val fromLine = document.getLineNumber(range.startOffset)
        val toLine = document.getLineNumber(range.endOffset)
        val segments = formatDslSegments(text, fromLine, toLine)
        if (segments.isEmpty()) return range
        var delta = 0
        var newStart = range.startOffset
        var newEnd = range.endOffset
        for (seg in segments) {
            val segStart = seg.startOffset + delta
            val segEnd = seg.endOffset + delta
            document.replaceString(segStart, segEnd, seg.text)
            if (segStart <= newStart) newStart = segStart
            if (segStart <= newEnd) newEnd = segStart + seg.text.length else newEnd += seg.text.length - (segEnd - segStart)
            delta += seg.text.length - (segEnd - segStart)
        }
        return TextRange(newStart, newEnd)
    }

    override fun indent(source: PsiFile, lineOffset: Int): String {
        // Enter 键续行缩进: 沿用上一行缩进,行尾为 '{' 时加一级
        val document = source.viewProvider.document ?: return "    "
        val text = document.text
        if (lineOffset <= 0 || lineOffset > text.length) return "    "
        val lineStart = text.lastIndexOf('\n', lineOffset - 2) + 1
        val prevLine = text.substring(lineStart, lineOffset - 1)
        val indent = prevLine.takeWhile { it == ' ' || it == '\t' }
        return if (prevLine.trimEnd().endsWith("{")) "$indent    " else indent
    }
}
