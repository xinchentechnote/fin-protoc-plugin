package com.xinchentechnote.packetdsl.core

/** 从 fin-proto 诊断派生的快速修复(纯文本逻辑,可单测)。 */
enum class QuickFixKind { INSERT_COMMA, META_SKELETON, PACKET_SKELETON }

class QuickFixEdit(
    val startLine: Int, // 0-based
    val startCol: Int, // 0-based
    val endLine: Int, // 0-based
    val endCol: Int, // 0-based
    val newText: String,
)

class QuickFix(
    val title: String,
    val kind: QuickFixKind,
    val edits: List<QuickFixEdit>,
)

/** 0-based 行/列的诊断信息(平台层换算后传入)。 */
class DiagnosticInfo(
    val message: String,
    val line: Int, // 0-based
    val col: Int, // 0-based
)

private val TYPE_START_RE = Regex("^(u?int\\d*|u\\d+|i\\d+|f32|f64|float\\d*|char|string|zchar|match|repeat)")

/**
 * 快速修复:
 * - "Unknown field type: X"  -> 追加 MetaData X 骨架
 * - "Unknown match value: X" -> 追加 packet X 骨架
 * - ANTLR 输入错误           -> 在上一行末尾补逗号
 */
fun buildQuickFixes(diagnostics: List<DiagnosticInfo>, text: String): List<QuickFix> {
    val fixes = mutableListOf<QuickFix>()
    val seen = mutableSetOf<String>()
    for (diag in diagnostics) {
        val fix = buildQuickFix(diag, text) ?: continue
        val key = "${fix.title}@${fix.edits.firstOrNull()?.startLine}:${fix.edits.firstOrNull()?.startCol}"
        if (key in seen) continue
        seen.add(key)
        fixes.add(fix)
    }
    return fixes
}

private fun buildQuickFix(diag: DiagnosticInfo, text: String): QuickFix? {
    val metaMatch = Regex("Unknown field type: ([A-Za-z_][A-Za-z_0-9]*)").find(diag.message)
    if (metaMatch != null) {
        return appendSkeleton(
            text,
            "MetaData ${metaMatch.groupValues[1]} {\n    uint32 field `描述`,\n}",
            "创建 MetaData \"${metaMatch.groupValues[1]}\"",
            QuickFixKind.META_SKELETON,
        )
    }
    val packetMatch = Regex("Unknown match value: ([A-Za-z_][A-Za-z_0-9]*)").find(diag.message)
    if (packetMatch != null) {
        return appendSkeleton(
            text,
            "packet ${packetMatch.groupValues[1]} {\n    uint32 msgType `消息类型`,\n}",
            "创建 packet \"${packetMatch.groupValues[1]}\"",
            QuickFixKind.PACKET_SKELETON,
        )
    }
    if (isInputError(diag.message)) {
        return missingCommaFix(diag, text)
    }
    return null
}

private fun isInputError(message: String): Boolean =
    message.startsWith("mismatched input") ||
        message.startsWith("extraneous input") ||
        message.startsWith("no viable alternative") ||
        message.startsWith("missing")

/**
 * 常见笔误是前一个字段行漏了逗号;ANTLR 把错误报告在下一行。
 * 提供在上一行末尾插入逗号的修复。
 */
private fun missingCommaFix(diag: DiagnosticInfo, text: String): QuickFix? {
    val lines = text.split('\n')
    val errorLine = (lines.getOrNull(diag.line) ?: "").trim()
    // 错误行应当看起来像新声明开始
    if (errorLine.isEmpty() || !TYPE_START_RE.containsMatchIn(errorLine)) return null
    var prev = diag.line - 1
    while (prev >= 0 && lines[prev].trim().isEmpty()) prev--
    if (prev < 0) return null
    val prevContent = lines[prev].trimEnd()
    if (Regex("[,;{]$").containsMatchIn(prevContent.trim())) return null
    return QuickFix(
        "在第 ${prev + 1} 行末尾插入逗号",
        QuickFixKind.INSERT_COMMA,
        listOf(QuickFixEdit(prev, prevContent.length, prev, prevContent.length, ",")),
    )
}

private fun appendSkeleton(text: String, skeleton: String, title: String, kindHint: QuickFixKind? = null): QuickFix {
    val lines = text.split('\n')
    val lastLine = lines.size - 1
    val lastCol = lines.last().length
    val prefix = if (text.endsWith('\n')) "" else "\n"
    val kind = if (kindHint == null) QuickFixKind.META_SKELETON else kindHint
    return QuickFix(
        title,
        kind,
        listOf(QuickFixEdit(lastLine, lastCol, lastLine, lastCol, "$prefix$skeleton\n")),
    )
}
