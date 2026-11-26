package com.xinchentechnote.packetdsl.core

enum class CompletionKind { KEYWORD, TYPE, ATTRIBUTE, METADATA, PACKET, FIELD, OPTION, OPTION_VALUE, SNIPPET }

class DslCompletionItem(
    val label: String,
    val kind: CompletionKind,
    val detail: String? = null,
)

private val topLevelKeywords = listOf(
    DslCompletionItem("root", CompletionKind.KEYWORD, "root packet"),
    DslCompletionItem("packet", CompletionKind.KEYWORD),
    DslCompletionItem("MetaData", CompletionKind.KEYWORD),
    DslCompletionItem("options", CompletionKind.KEYWORD),
)

private val fieldStartKeywords = listOf(
    DslCompletionItem("repeat", CompletionKind.KEYWORD),
    DslCompletionItem("match", CompletionKind.KEYWORD, "match <key> as <name> { ... }"),
)

private val attributes = listOf(
    DslCompletionItem("@lengthOf", CompletionKind.ATTRIBUTE, "@lengthOf(<lenField>)"),
    DslCompletionItem("@calculatedFrom", CompletionKind.ATTRIBUTE, "@calculatedFrom(\"<field1,field2>\")"),
    DslCompletionItem("@leftPad", CompletionKind.ATTRIBUTE, "@leftPad('0')"),
    DslCompletionItem("@rightPad", CompletionKind.ATTRIBUTE, "@rightPad('0')"),
    DslCompletionItem("@tag", CompletionKind.ATTRIBUTE, "@tag(<number>)"),
)

private val basicTypes: List<DslCompletionItem> = listOf(
    "uint8", "uint16", "uint32", "uint64",
    "int8", "int16", "int32", "int64",
    "float32", "float64",
    "char", "string",
).map { DslCompletionItem(it, CompletionKind.TYPE) }

private val fixedStringTypes = listOf(
    DslCompletionItem("char[N]", CompletionKind.TYPE, "定长字符串，N 为长度"),
    DslCompletionItem("zchar[N]", CompletionKind.TYPE, "定长字符串（左侧补 0），N 为长度"),
)

// 语法接受的别名 (u8 == uint8 等)
private val typeAliases: List<DslCompletionItem> =
    listOf("u8", "u16", "u32", "u64", "i8", "i16", "i32", "i64", "f32", "f64")
        .map { DslCompletionItem(it, CompletionKind.TYPE) }

val snippets = listOf(
    DslCompletionItem("packet", CompletionKind.SNIPPET, "packet definition skeleton"),
    DslCompletionItem("root packet", CompletionKind.SNIPPET, "root packet definition skeleton"),
    DslCompletionItem("MetaData", CompletionKind.SNIPPET, "MetaData block skeleton"),
    DslCompletionItem("match", CompletionKind.SNIPPET, "match dispatch block skeleton"),
    DslCompletionItem("options", CompletionKind.SNIPPET, "options block skeleton"),
)

val snippetBodies: Map<String, String> = mapOf(
    "packet" to "packet \${1:Name} {\n    uint32 \${2:id} `\${3:description}`,\n}",
    "root packet" to "root packet \${1:Name} {\n    uint32 \${2:id} `\${3:description}`,\n}",
    "MetaData" to "MetaData \${1:Name} {\n    uint32 \${2:field} `\${3:description}`,\n}",
    "match" to "match \${1:key} as \${2:Name} {\n    \${3:1} : \${4:PacketA},\n    \${5:2} : \${6:PacketB},\n}",
    "options" to "options {\n    LittleEndian = \${1|true,false|};\n}",
    "char[N]" to "char[\${1:8}]",
    "zchar[N]" to "zchar[\${1:8}]",
)

private val optionNames = listOf(
    DslCompletionItem("StringPrefixLenType", CompletionKind.OPTION, "u8 | u16 | u32 | u64"),
    DslCompletionItem("ArrayPrefixLenType", CompletionKind.OPTION, "u8 | u16 | u32 | u64"),
    DslCompletionItem("LittleEndian", CompletionKind.OPTION, "true | false"),
    DslCompletionItem("JavaPackage", CompletionKind.OPTION, "package name"),
    DslCompletionItem("GoPackage", CompletionKind.OPTION, "package name"),
    DslCompletionItem("GoModule", CompletionKind.OPTION, "module name"),
    DslCompletionItem("FixedStringPadFromLeft", CompletionKind.OPTION, "true | false"),
    DslCompletionItem("FixedStringPadChar", CompletionKind.OPTION, "'0' | ' '"),
)

private val optionValues: Map<String, List<String>> = mapOf(
    "StringPrefixLenType" to listOf("u8", "u16", "u32", "u64"),
    "ArrayPrefixLenType" to listOf("u8", "u16", "u32", "u64"),
    "LittleEndian" to listOf("true", "false"),
    "FixedStringPadFromLeft" to listOf("true", "false"),
    "FixedStringPadChar" to listOf("'0'", "' '"),
)

private val REGEX_ATTR_ARG = Regex("@(lengthOf|calculatedFrom)\\s*\\(\\s*(\"?)([^\")]*)$")

/**
 * 计算文档中光标位置的补全候选。
 * 纯文本+模型推断,不依赖运行时,可单测。
 *
 * 上下文感知: 行注释内无候选;声明中间(类型词之后)无候选;
 * MetaData 块内只有类型;文件顶层只有顶层关键字;属性参数位只有字段名。
 *
 * @param textBeforeCursor 光标之前的全文
 * @param model 已解析模型(解析失败时可为 null)
 */
fun computeCompletions(textBeforeCursor: String, model: BinaryModel?): List<DslCompletionItem> {
    val linePrefix = textBeforeCursor.substringAfterLast('\n', textBeforeCursor)

    // 行注释内 -> 无建议
    if (linePrefix.contains("//")) return emptyList()

    // @lengthOf(...) / @calculatedFrom("...") 的参数 -> 字段名
    val attrArg = REGEX_ATTR_ARG.find(linePrefix)
    if (attrArg != null) {
        return prefixFilter(fieldItems(model, textBeforeCursor), attrArg.groupValues[3])
    }

    // "@..." -> 字段属性
    if (linePrefix.trimStart().startsWith("@")) {
        return prefixFilter(attributes, linePrefix.trimStart())
    }

    if (isInsideBlock(textBeforeCursor, "options")) {
        // `OptionName = ` 之后建议允许的取值
        val eq = linePrefix.indexOf('=')
        if (eq >= 0) {
            val name = linePrefix.substring(0, eq).trim()
            val values = optionValues[name]
            if (values != null) {
                return prefixFilter(values.map { DslCompletionItem(it, CompletionKind.OPTION_VALUE) }, linePrefix.substring(eq + 1).trimStart())
            }
            return emptyList()
        }
        return prefixFilter(optionNames, linePrefix.trimStart())
    }

    if (isInsideBlock(textBeforeCursor, "match")) {
        // match 分支映射到 packet 名(只按行尾已输入的单词过滤,如 "1 : Lo" -> "Lo")
        return prefixFilter(packetItems(model), trailingWord(linePrefix))
    }

    // 结构位置: 当前行已有多少个标识符?
    val trimmed = linePrefix.trimStart()
    val words = if (trimmed.isNotEmpty()) trimmed.split(Regex("\\s+")) else emptyList()
    if (words.size >= 2) {
        // 声明中间,如 "uint32 myfi|" — 字段名自由命名,不提示
        return emptyList()
    }

    // 行首 token: 由作用域决定能从哪里开始
    if (isInsideBlock(textBeforeCursor, "MetaData")) {
        // MetaData 声明总是以类型开头
        return prefixFilter(basicTypes + fixedStringTypes + typeAliases, trimmed)
    }
    val stripped = textBeforeCursor.split('\n').joinToString("\n") { stripCommentsAndStrings(it) }
    if (braceDepth(stripped) == 0) {
        // 文件顶层: 只有顶层构造
        return prefixFilter(topLevelKeywords + snippets, trimmed)
    }
    // packet / 内嵌对象体内: 字段定义的开始
    return prefixFilter(
        fieldStartKeywords + basicTypes + fixedStringTypes + typeAliases + metaItems(model) + packetItems(model),
        trimmed,
    )
}

/** 剥离注释与字符串后的花括号深度。 */
private fun braceDepth(text: String): Int {
    var depth = 0
    for (ch in text) {
        if (ch == '{') depth++ else if (ch == '}') depth--
    }
    return depth
}

private fun prefixFilter(items: List<DslCompletionItem>, prefix: String): List<DslCompletionItem> {
    if (prefix.isEmpty()) return items
    val lower = prefix.lowercase()
    return items.filter { it.label.lowercase().startsWith(lower) }
}

private fun metaItems(model: BinaryModel?): List<DslCompletionItem> {
    val names = linkedSetOf<String>().apply {
        addAll(model?.metaBlockPositions?.keys ?: emptySet())
        addAll(model?.metaDataMap?.keys ?: emptySet())
    }
    return names.map { DslCompletionItem(it, CompletionKind.METADATA) }
}

private fun packetItems(model: BinaryModel?): List<DslCompletionItem> =
    (model?.packetMaps?.keys ?: emptySet()).map { DslCompletionItem(it, CompletionKind.PACKET) }

/** 光标所在 packet 的字段名 — 主要用于 @lengthOf 目标。 */
private fun fieldItems(model: BinaryModel?, textBeforeCursor: String): List<DslCompletionItem> {
    if (model == null) return emptyList()
    val cursorLine = textBeforeCursor.count { it == '\n' } + 1
    var current: Packet? = null
    for (pkt in model.packets) {
        if (pkt.line <= cursorLine && (current == null || pkt.line >= current.line)) {
            current = pkt
        }
    }
    val names = linkedSetOf<String>()
    current?.fields?.forEach { if (it.type != "match") names.add(it.name) }
    return names.map { DslCompletionItem(it, CompletionKind.FIELD) }
}

/** 行尾已输入的单词(用于局部过滤,比整行过滤更精准)。 */
private fun trailingWord(linePrefix: String): String {
    val trimmed = linePrefix.trimEnd()
    val m = Regex("[A-Za-z_][A-Za-z_0-9]*$").find(trimmed) ?: return ""
    return m.value
}

/**
 * 启发式块检测: 光标之前最后一个 `keyword ... {` 之后没有配对的 `}` 时返回 true。
 */
private fun isInsideBlock(textBeforeCursor: String, keyword: String): Boolean {
    val re = Regex("\\b${keyword}\\b[^{]*\\{")
    var last: MatchResult? = null
    for (m in re.findAll(textBeforeCursor)) last = m
    last ?: return false
    val after = textBeforeCursor.substring(last.range.last + 1)
    var depth = 1
    for (ch in after) {
        if (ch == '{') {
            depth++
        } else if (ch == '}') {
            depth--
            if (depth <= 0) return false
        }
    }
    return true
}
