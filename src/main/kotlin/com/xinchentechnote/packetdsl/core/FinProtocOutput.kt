package com.xinchentechnote.packetdsl.core

class CompileError(
    /** fin-protoc 报告的行,1-based */
    val line: Int,
    /** fin-protoc 报告的列,1-based */
    val col: Int,
    val msg: String,
)

private val ERROR_LINE_RE = Regex("Syntax error at line (\\d+), column (\\d+): (.*)")

/**
 * 解析 fin-protoc CLI 输出为可定位错误。
 * Go 编译器每个模型错误打印一行:
 *   "Syntax error at line 12, column 5: Duplicate packet definition: X"
 * 无位置的输出(生成器失败等)留给控制台展示。
 */
fun parseCompileErrors(output: String): List<CompileError> {
    val errors = mutableListOf<CompileError>()
    for (line in output.split('\n')) {
        val m = ERROR_LINE_RE.find(line.trim())
        if (m != null) {
            errors.add(CompileError(m.groupValues[1].toInt(), m.groupValues[2].toInt(), m.groupValues[3].trim()))
        }
    }
    return errors
}
