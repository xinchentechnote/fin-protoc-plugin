package com.xinchentechnote.packetdsl.annotator

import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.ExternalAnnotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiFile
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.core.BinaryModel
import com.xinchentechnote.packetdsl.core.DiagnosticInfo
import com.xinchentechnote.packetdsl.core.QuickFix
import com.xinchentechnote.packetdsl.core.QuickFixKind
import com.xinchentechnote.packetdsl.core.buildQuickFixes

/**
 * 语法 + 语义诊断(移植自 VSCode 版的 model.syntaxErrors):
 * 一次解析产生全部问题,可附带快速修复(补逗号 / 生成 MetaData / packet 骨架)。
 */
class PacketDslAnnotator : ExternalAnnotator<PacketDslAnnotator.Info, List<PacketDslAnnotator.Problem>>() {

    class Info(val text: String, val model: BinaryModel)

    class Problem(
        val message: String,
        val range: TextRange,
        val fixes: List<QuickFix>,
    )

    override fun collectInformation(file: PsiFile): Info? {
        if (file !is PacketDslFile) return null
        return Info(file.text, PacketDslModels.getModel(file))
    }

    override fun doAnnotate(info: Info?): List<Problem>? {
        info ?: return null
        if (info.model.syntaxErrors.isEmpty()) return null
        val text = info.text
        val lineStarts = computeLineStarts(text)
        val diagnostics = info.model.syntaxErrors.map {
            DiagnosticInfo(it.msg, it.line - 1, it.startCol) // 转 0-based
        }
        val fixes = buildQuickFixes(diagnostics, text)
        val problems = mutableListOf<Problem>()
        for (err in info.model.syntaxErrors) {
            val lineStart = lineStarts.getOrNull(err.line - 1) ?: text.length
            val start = (lineStart + err.startCol).coerceIn(0, text.length)
            val end = (lineStart + err.stopCol).coerceIn(start, text.length)
            val matching = fixes.filter { f ->
                val e = f.edits.firstOrNull() ?: return@filter false
                if (f.kind == QuickFixKind.INSERT_COMMA) e.startLine == err.line - 1 else true
            }
            problems.add(Problem(err.msg, TextRange(start, end), matching))
        }
        return problems
    }

    override fun apply(file: PsiFile, problems: List<Problem>?, holder: AnnotationHolder) {
        problems ?: return
        for (problem in problems) {
            val builder = holder
                .newAnnotation(HighlightSeverity.ERROR, problem.message)
                .range(problem.range)
            for (fix in problem.fixes) {
                when (fix.kind) {
                    QuickFixKind.INSERT_COMMA -> {
                        val e = fix.edits.first()
                        builder.withFix(TextEditIntention(e.startLine, e.startCol, e.endLine, e.endCol, e.newText, fix.title))
                    }
                    QuickFixKind.META_SKELETON, QuickFixKind.PACKET_SKELETON -> {
                        val e = fix.edits.first()
                        builder.withFix(AppendSkeletonIntention(e.newText.trimEnd('\n'), fix.title))
                    }
                }
            }
            builder.create()
        }
    }

    private fun computeLineStarts(text: String): IntArray {
        val starts = mutableListOf(0)
        for (i in text.indices) {
            if (text[i] == '\n') starts.add(i + 1)
        }
        return starts.toIntArray()
    }
}
