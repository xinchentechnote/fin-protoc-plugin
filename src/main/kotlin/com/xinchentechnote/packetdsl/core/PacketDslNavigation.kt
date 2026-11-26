package com.xinchentechnote.packetdsl.core

import kotlin.math.max

enum class DefinitionKind { META_BLOCK, META, PACKET, FIELD }

class DefinitionTarget(
    val kind: DefinitionKind,
    val name: String,
    /** 名称 token 所在行,1-based */
    val line: Int,
    /** 名称 token 所在列,0-based */
    val col: Int,
    /** hover 用的可读描述 */
    val detail: String,
)

/**
 * 在当前文档内把光标下的词解析到定义。
 * 查找顺序: 光标所在 packet 的字段(含内嵌) -> MetaData 成员 -> MetaData 块 -> packet,
 * 保证同名冲突时内层引用优先于全局名。
 */
fun resolveDefinition(model: BinaryModel, word: String, cursorLine: Int): DefinitionTarget? {
    if (word.isEmpty()) return null
    val packet = findPacketAtLine(model, cursorLine)
    val field = packet?.let { findFieldDeep(it, word) }
    if (field != null) {
        return DefinitionTarget(DefinitionKind.FIELD, field.name, field.nameLine, field.nameCol, describeField(field))
    }

    val meta = model.metaDataMap[word]
    if (meta != null) {
        return DefinitionTarget(
            DefinitionKind.META, meta.name, meta.nameLine, meta.nameCol,
            "${meta.type} ${meta.name}${if (meta.description.isNotEmpty()) " — ${meta.description}" else ""}",
        )
    }

    val blockPos = model.metaBlockPositions[word]
    if (blockPos != null) {
        val entryCount = countMetaEntries(model, word)
        return DefinitionTarget(DefinitionKind.META_BLOCK, word, blockPos.line, blockPos.col, "MetaData $word（复合类型，$entryCount 个成员）")
    }

    val pkt = model.packetMaps[word]
    if (pkt != null) {
        return DefinitionTarget(DefinitionKind.PACKET, pkt.name, pkt.line, pkt.startCol, describePacket(model, pkt))
    }
    return null
}

enum class SymbolKind { PACKET, METADATA, FIELD, MATCH, MATCH_PAIR, INNER_OBJECT, OPTIONS }

class FlatSymbol(
    val name: String,
    val kind: SymbolKind,
    val detail: String?,
    val line: Int,
    val col: Int,
    val children: MutableList<FlatSymbol> = mutableListOf(),
)

/** 大纲树(packet / MetaData 块 / options 及其字段)。 */
fun buildDocumentSymbols(model: BinaryModel, text: String): List<FlatSymbol> {
    val symbols = mutableListOf<FlatSymbol>()

    for (meta in model.metaDataMap.values) {
        // 有块名时把成员归组到对应 MetaData 块
        val blockName = findMetaBlockOfLine(model, meta.line)
        val blockPos = blockName?.let { model.metaBlockPositions[it] }
        if (blockPos != null) {
            var blockSymbol = symbols.find { it.kind == SymbolKind.METADATA && it.line == blockPos.line }
            if (blockSymbol == null) {
                blockSymbol = FlatSymbol(blockName!!, SymbolKind.METADATA, "MetaData", blockPos.line, blockPos.col)
                symbols.add(blockSymbol)
            }
            if (blockSymbol.children.none { it.name == meta.name }) {
                blockSymbol.children.add(
                    FlatSymbol(
                        meta.name, SymbolKind.FIELD,
                        "${meta.type}${if (meta.description.isNotEmpty()) " ${meta.description}" else ""}",
                        meta.nameLine, meta.nameCol,
                    ),
                )
            }
        } else {
            symbols.add(FlatSymbol(meta.name, SymbolKind.FIELD, meta.type, meta.nameLine, meta.nameCol))
        }
    }

    for (pkt in model.packets) {
        val sym = FlatSymbol(
            pkt.name, SymbolKind.PACKET,
            if (pkt.isRoot) "root packet" else "packet", pkt.line, pkt.startCol,
        )
        pkt.fields.forEach { sym.children.add(fieldToSymbol(it)) }
        symbols.add(sym)
    }

    findOptionsBlock(text)?.let { options ->
        symbols.add(FlatSymbol("options", SymbolKind.OPTIONS, "options", options.first, options.second))
    }

    return symbols.sortedWith(compareBy({ it.line }, { it.col }))
}

private fun fieldToSymbol(f: Field): FlatSymbol {
    if (f.type == "match") {
        val sym = FlatSymbol(f.name, SymbolKind.MATCH, "match ${f.matchType ?: ""}", f.nameLine, f.nameCol)
        f.matchPairs.forEach { p ->
            sym.children.add(FlatSymbol("${p.key} : ${p.value}", SymbolKind.MATCH_PAIR, null, p.line, p.startCol))
        }
        return sym
    }
    if (f.inerObject != null) {
        val sym = FlatSymbol(f.name, SymbolKind.INNER_OBJECT, if (f.isRepeat) "repeat 内嵌对象" else "内嵌对象", f.nameLine, f.nameCol)
        f.inerObject.fields.forEach { sym.children.add(fieldToSymbol(it)) }
        return sym
    }
    return FlatSymbol(f.name, SymbolKind.FIELD, describeField(f), f.nameLine, f.nameCol)
}

class FlatFoldingRange(
    val startLine: Int,
    val endLine: Int,
)

/**
 * 基于花括号匹配的折叠区间(packet/MetaData/match/内嵌对象的 {...})。
 * 统计前先剥离每行的行注释与字符串。
 */
fun computeFoldingRanges(text: String): List<FlatFoldingRange> {
    val lines = text.split('\n')
    val ranges = mutableListOf<FlatFoldingRange>()
    val stack = mutableListOf<Int>()
    lines.forEachIndexed { idx, raw ->
        for (ch in stripCommentsAndStrings(raw)) {
            if (ch == '{') {
                stack.add(idx)
            } else if (ch == '}') {
                val start = stack.removeLastOrNull()
                if (start != null && idx > start) {
                    ranges.add(FlatFoldingRange(start, idx))
                }
            }
        }
    }
    return ranges
}

/** 剥离单行中的行注释与引号/反引号字符串,避免其中的花括号干扰计数。 */
fun stripCommentsAndStrings(line: String): String {
    val out = StringBuilder()
    var inString: Char? = null
    var i = 0
    while (i < line.length) {
        val ch = line[i]
        if (inString != null) {
            if (ch == inString) inString = null
            i++
            continue
        }
        if (ch == '"' || ch == '`' || ch == '\'') {
            inString = ch
            i++
            continue
        }
        if (ch == '/' && i + 1 < line.length && line[i + 1] == '/') {
            break
        }
        out.append(ch)
        i++
    }
    return out.toString()
}

open class EditSpan(
    /** 出现处所在行,1-based */
    val line: Int,
    /** 所在列,0-based */
    val col: Int,
    val length: Int,
)

class ReferenceSpan(
    line: Int,
    col: Int,
    length: Int,
    val kind: ReferenceKind,
) : EditSpan(line, col, length)

enum class ReferenceKind { DECLARATION, REFERENCE }

/**
 * 收集光标符号的声明与全部引用。
 * 引用来自模型的精确 token 位置,外加从原文扫描的属性参数:
 * - packet   -> 声明 + match 分派值
 * - field    -> 声明 + match key + @lengthOf/@calculatedFrom 参数
 * - meta/块  -> 声明 + 字段与 meta 条目的声明类型标识符
 */
fun collectReferences(model: BinaryModel, text: String, word: String, cursorLine: Int): List<ReferenceSpan> {
    if (!isValidIdentifier(word)) return emptyList()
    val target = resolveDefinition(model, word, cursorLine) ?: return emptyList()
    val spans = mutableListOf<ReferenceSpan>()
    spans.add(ReferenceSpan(target.line, target.col, word.length, ReferenceKind.DECLARATION))

    when (target.kind) {
        DefinitionKind.PACKET -> {
            forEachMatchPair(model) { pair, _ ->
                if (pair.value == word && pair.valueLine > 0) {
                    spans.add(ReferenceSpan(pair.valueLine, pair.valueCol, word.length, ReferenceKind.REFERENCE))
                }
            }
        }
        DefinitionKind.FIELD -> {
            for (pkt in model.packets) {
                for (f in pkt.fields) {
                    if (f.type == "match" && f.matchType == word && f.matchKeyLine > 0) {
                        spans.add(ReferenceSpan(f.matchKeyLine, f.matchKeyCol, word.length, ReferenceKind.REFERENCE))
                    }
                }
            }
            for (span in findAttributeArgReferences(text, word)) {
                spans.add(ReferenceSpan(span.line, span.col, span.length, ReferenceKind.REFERENCE))
            }
        }
        else -> {
            // metaBlock 或 meta 条目: 重命名声明类型标识符的引用
            forEachFieldDeep(model) { f ->
                if (f.declaredType == word && f.typeLine > 0) {
                    spans.add(ReferenceSpan(f.typeLine, f.typeCol, word.length, ReferenceKind.REFERENCE))
                }
            }
            for (meta in model.metaDataMap.values) {
                if (meta.type == word && meta.typeLine > 0) {
                    spans.add(ReferenceSpan(meta.typeLine, meta.typeCol, word.length, ReferenceKind.REFERENCE))
                }
            }
        }
    }
    return dedupeSpans(spans)
}

/** 重命名光标符号时所有需要替换的出现位置。 */
fun computeRename(model: BinaryModel, text: String, oldName: String, newName: String, cursorLine: Int): List<EditSpan> {
    if (!isValidIdentifier(newName)) return emptyList()
    return collectReferences(model, text, oldName, cursorLine)
}

/**
 * 重命名为 newName 是否会与同命名空间的现有定义冲突,
 * 冲突时返回可读原因,否则返回 null。
 */
fun detectRenameCollision(model: BinaryModel, word: String, newName: String, cursorLine: Int): String? {
    val target = resolveDefinition(model, word, cursorLine) ?: return null
    return when (target.kind) {
        DefinitionKind.PACKET -> {
            if (model.packetMaps.containsKey(newName)) return "packet \"$newName\" 已存在"
            if (model.metaBlockPositions.containsKey(newName)) return "MetaData 块 \"$newName\" 已存在"
            null
        }
        DefinitionKind.META_BLOCK -> {
            if (model.metaBlockPositions.containsKey(newName)) return "MetaData 块 \"$newName\" 已存在"
            if (model.packetMaps.containsKey(newName)) return "packet \"$newName\" 已存在"
            null
        }
        DefinitionKind.META ->
            if (model.metaDataMap.containsKey(newName)) "MetaData 字段 \"$newName\" 已存在" else null
        DefinitionKind.FIELD -> {
            // 字段名须在其所属 packet 内唯一
            val owner = findPacketContainingField(model, word, target.line) ?: return null
            fun clash(fields: List<Field>): Boolean =
                fields.any { it.name == newName && !(it.nameLine == target.line && it.name == word) } ||
                    fields.any { it.inerObject != null && clash(it.inerObject.fields) }
            if (clash(owner.fields)) "字段 \"$newName\" 在 packet ${owner.name} 中已存在" else null
        }
    }
}

private fun findPacketContainingField(model: BinaryModel, name: String, declLine: Int): Packet? =
    model.packets.find { pkt ->
        fun contains(fields: List<Field>): Boolean =
            fields.any { it.name == name && it.nameLine == declLine } ||
                fields.any { it.inerObject != null && contains(it.inerObject.fields) }
        contains(pkt.fields)
    }

fun isValidIdentifier(name: String): Boolean = REGEX_IDENTIFIER.matches(name)

private val REGEX_IDENTIFIER = Regex("^[A-Za-z_][A-Za-z_0-9]*$")

private fun forEachMatchPair(model: BinaryModel, fn: (MatchPair, Field) -> Unit) {
    for (pkt in model.packets) {
        forEachFieldDeepInPacket(pkt) { f ->
            if (f.type == "match") {
                f.matchPairs.forEach { fn(it, f) }
            }
        }
    }
}

private fun forEachFieldDeep(model: BinaryModel, fn: (Field) -> Unit) {
    for (pkt in model.packets) {
        forEachFieldDeepInPacket(pkt, fn)
    }
}

private fun forEachFieldDeepInPacket(packet: Packet, fn: (Field) -> Unit) {
    fun walk(fields: List<Field>) {
        for (f in fields) {
            fn(f)
            f.inerObject?.let { walk(it.fields) }
        }
    }
    walk(packet.fields)
}

private fun findAttributeArgReferences(text: String, oldName: String): List<EditSpan> {
    val spans = mutableListOf<EditSpan>()
    val lineStarts = computeLineStarts(text)
    fun offsetToSpan(offset: Int, length: Int): EditSpan {
        var line = 0
        while (line + 1 < lineStarts.size && lineStarts[line + 1] <= offset) line++
        return EditSpan(line + 1, offset - lineStarts[line], length)
    }

    val lengthOfRe = Regex("@lengthOf\\s*\\(\\s*([A-Za-z_][A-Za-z_0-9]*)\\s*\\)")
    for (m in lengthOfRe.findAll(text)) {
        val group = m.groups[1]!!
        if (group.value == oldName) {
            spans.add(offsetToSpan(group.range.first, oldName.length))
        }
    }

    val calcRe = Regex("@calculatedFrom\\s*\\(\\s*\"([^\"]*)\"\\s*\\)")
    for (m in calcRe.findAll(text)) {
        val listText = m.groups[1]!!.value
        val listOffset = m.groups[1]!!.range.first
        var searchFrom = 0
        while (true) {
            val rel = listText.indexOf(oldName, searchFrom)
            if (rel < 0) break
            val before = rel == 0 || !REGEX_WORD_CHAR.matches(listText[rel - 1].toString())
            val afterIdx = rel + oldName.length
            val after = afterIdx >= listText.length || !REGEX_WORD_CHAR.matches(listText[afterIdx].toString())
            if (before && after) {
                spans.add(offsetToSpan(listOffset + rel, oldName.length))
            }
            searchFrom = rel + 1
        }
    }
    return spans
}

private val REGEX_WORD_CHAR = Regex("^[A-Za-z_0-9]$")

private fun computeLineStarts(text: String): IntArray {
    val starts = mutableListOf(0)
    for (i in text.indices) {
        if (text[i] == '\n') starts.add(i + 1)
    }
    return starts.toIntArray()
}

private fun dedupeSpans(spans: List<ReferenceSpan>): List<ReferenceSpan> {
    val seen = mutableSetOf<String>()
    return spans.filter { s ->
        val key = "${s.line}:${s.col}"
        if (key in seen) false else {
            seen.add(key)
            true
        }
    }
}

fun findPacketAtLine(model: BinaryModel, line: Int): Packet? {
    var current: Packet? = null
    for (pkt in model.packets) {
        if (pkt.line <= line && (current == null || pkt.line >= current.line)) {
            current = pkt
        }
    }
    return current
}

private fun findFieldDeep(packet: Packet, name: String): Field? {
    for (f in packet.fields) {
        if (f.name == name) return f
        if (f.inerObject != null) {
            findFieldDeep(f.inerObject, name)?.let { return it }
        }
    }
    return null
}

fun findFieldDeepPublic(packet: Packet, name: String): Field? = findFieldDeep(packet, name)

private fun findMetaBlockOfLine(model: BinaryModel, line: Int): String? {
    var best: String? = null
    var bestLine = -1
    for ((name, pos) in model.metaBlockPositions) {
        if (pos.line <= line && pos.line > bestLine) {
            best = name
            bestLine = pos.line
        }
    }
    return best
}

private fun countMetaEntries(model: BinaryModel, blockName: String): Int {
    val pos = model.metaBlockPositions[blockName] ?: return 0
    // 块作用域在下一个 MetaData 块开始处结束
    var nextBlockLine = Int.MAX_VALUE
    for (other in model.metaBlockPositions.values) {
        if (other.line > pos.line && other.line < nextBlockLine) nextBlockLine = other.line
    }
    var count = 0
    for (meta in model.metaDataMap.values) {
        if (meta.line > pos.line && meta.line < nextBlockLine) count++
    }
    return count
}

fun describeField(f: Field): String {
    val parts = mutableListOf(f.type.ifEmpty { "object" })
    if (f.isRepeat) parts.add("repeat")
    f.lengthOfField?.let { parts.add("@lengthOf($it)") }
    f.checkSumType?.let { parts.add("@calculatedFrom($it)") }
    f.paddingAttr?.let { parts.add("padding $it") }
    f.tag?.let { parts.add("@tag($it)") }
    if (f.doc.isNotEmpty()) parts.add(f.doc)
    return parts.joinToString(" · ")
}

fun describePacket(model: BinaryModel, pkt: Packet): String {
    val kind = if (pkt.isRoot) "root packet" else "packet"
    val fieldNames = pkt.fields.map { it.name }.filter { it.isNotEmpty() }.take(8).joinToString(", ")
    return "$kind ${pkt.name}（${pkt.fields.size} 个字段）${if (fieldNames.isNotEmpty()) "\n\n$fieldNames" else ""}"
}

fun findOptionsBlock(text: String): Pair<Int, Int>? {
    val lines = text.split('\n')
    for ((i, line) in lines.withIndex()) {
        val col = line.indexOf("options")
        if (col >= 0) return max(i + 1, 1) to col
    }
    return null
}
