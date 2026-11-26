package com.xinchentechnote.packetdsl.core

import org.antlr.v4.runtime.Token

/**
 * 坐标系约定(与 VSCode 版一致,见其 DESIGN.md §5):
 * - ANTLR token: line 1-based, col 0-based
 * - 模型字段: 与 ANTLR 一致,不做转换
 * - 平台层负责统一换算
 */

class DslSyntaxError(
    val line: Int,
    val startCol: Int,
    val stopCol: Int,
    val msg: String,
)

class SyntaxErrorCollector : org.antlr.v4.runtime.ANTLRErrorListener {
    val errors = mutableListOf<DslSyntaxError>()

    override fun syntaxError(
        recognizer: org.antlr.v4.runtime.Recognizer<*, *>?,
        offendingSymbol: Any?,
        line: Int,
        charPositionInLine: Int,
        msg: String,
        e: org.antlr.v4.runtime.RecognitionException?,
    ) {
        // 高亮整个出错 token
        val width = (offendingSymbol as? Token)?.text?.length ?: 1
        errors.add(DslSyntaxError(line, charPositionInLine, charPositionInLine + width, msg))
    }

    override fun reportAmbiguity(
        recognizer: org.antlr.v4.runtime.Parser?,
        dfa: org.antlr.v4.runtime.dfa.DFA?,
        startIndex: Int,
        stopIndex: Int,
        exact: Boolean,
        ambigAlts: java.util.BitSet?,
        configs: org.antlr.v4.runtime.atn.ATNConfigSet?,
    ) = Unit

    override fun reportAttemptingFullContext(
        recognizer: org.antlr.v4.runtime.Parser?,
        dfa: org.antlr.v4.runtime.dfa.DFA?,
        startIndex: Int,
        stopIndex: Int,
        conflictingAlts: java.util.BitSet?,
        configs: org.antlr.v4.runtime.atn.ATNConfigSet?,
    ) = Unit

    override fun reportContextSensitivity(
        recognizer: org.antlr.v4.runtime.Parser?,
        dfa: org.antlr.v4.runtime.dfa.DFA?,
        startIndex: Int,
        stopIndex: Int,
        prediction: Int,
        configs: org.antlr.v4.runtime.atn.ATNConfigSet?,
    ) = Unit
}

val OPTIONS: Map<String, Set<String>> = mapOf(
    "StringPrefixLenType" to setOf("u8", "u16", "u32", "u64"),
    "ArrayPrefixLenType" to setOf("u8", "u16", "u32", "u64"),
    "LittleEndian" to setOf("true", "false"),
    "JavaPackage" to emptySet(),
    "GoPackage" to emptySet(),
    "GoModule" to emptySet(),
    "FixedStringPadFromLeft" to setOf("true", "false"),
    "FixedStringPadChar" to setOf("'0'", "' '"),
)

val BASIC_TYPES: Set<String> = setOf(
    "char", "u8", "u16", "u32", "u64", "i8", "i16", "i32", "i64", "f32", "f64", "string",
    "uint8", "uint16", "uint32", "uint64", "int8", "int16", "int32", "int64", "float32", "float64", "char[]",
)

fun isFixedStringType(type: String): Boolean =
    (type.startsWith("char[") || type.startsWith("zchar[")) && type.endsWith("]")

class MetaBlockPosition(
    val name: String,
    val line: Int,
    val col: Int,
)

class MetaData(
    val name: String,
    val type: String,
    val basicType: String,
    val description: String,
    val line: Int = 0,
    val startCol: Int = 0,
    val stopCol: Int = 0,
    val nameLine: Int = 0,
    val nameCol: Int = 0,
    val typeLine: Int = 0,
    val typeCol: Int = 0,
)

class MatchPair(
    val key: String,
    val value: String,
    val line: Int = 0,
    val startCol: Int = 0,
    val stopCol: Int = 0,
    val valueLine: Int = 0,
    val valueCol: Int = 0,
)

class Packet(
    val name: String,
    val isRoot: Boolean,
    val fields: MutableList<Field> = mutableListOf(),
    val matchFields: MutableMap<String, MutableList<MatchPair>> = mutableMapOf(),
    val line: Int = 0,
    val startCol: Int = 0,
    val stopCol: Int = 0,
)

class Field(
    var name: String,
    var type: String,
    var lengthOfField: String? = null,
    var isRepeat: Boolean = false,
    val inerObject: Packet? = null,
    var doc: String = "",
    var matchType: String? = null,
    var checkSumType: String? = null,
    val matchPairs: MutableList<MatchPair> = mutableListOf(),
    var line: Int = 0,
    var startCol: Int = 0,
    var stopCol: Int = 0,
    var paddingAttr: String? = null,
    var tag: Int? = null,
    var nameLine: Int = 0,
    var nameCol: Int = 0,
    // 声明类型的原始文本及其 token 位置(仅标识符类型)
    var declaredType: String? = null,
    var typeLine: Int = 0,
    var typeCol: Int = 0,
    var matchKeyLine: Int = 0,
    var matchKeyCol: Int = 0,
) {
    override fun toString(): String =
        "Field(name: $name, type: $type, isRepeat: $isRepeat, lengthOfField: $lengthOfField, doc: $doc, line: $line, startCol: $startCol, stopCol: $stopCol)"
}

class BinaryModel {
    var rootPacket: Packet? = null
    val metaDataMap = linkedMapOf<String, MetaData>()
    // MetaData 块名可作为字段声明中的复合类型,value 为块名 token 的位置
    val metaBlockPositions = linkedMapOf<String, MetaBlockPosition>()
    val options = linkedMapOf<String, String>()
    val packets = mutableListOf<Packet>()
    val packetMaps = linkedMapOf<String, Packet>()
    val syntaxErrors = mutableListOf<DslSyntaxError>()

    fun addSyntaxError(error: DslSyntaxError) {
        syntaxErrors.add(error)
    }

    fun addMetaBlock(name: String, line: Int, startCol: Int, stopCol: Int) {
        if (metaBlockPositions.containsKey(name)) {
            addSyntaxError(DslSyntaxError(line, startCol, stopCol, "Duplicate metadata block definition: $name"))
            return
        }
        metaBlockPositions[name] = MetaBlockPosition(name, line, startCol)
    }

    fun addMetaData(meta: MetaData) {
        if (metaDataMap.containsKey(meta.name)) {
            addSyntaxError(DslSyntaxError(meta.line, meta.startCol, meta.stopCol, "Duplicate metadata definition: ${meta.name}"))
            return
        }
        metaDataMap[meta.name] = meta
    }

    fun addOption(name: String, value: String, line: Int, startCol: Int, stopCol: Int) {
        if (!OPTIONS.containsKey(name)) {
            addSyntaxError(
                DslSyntaxError(line, startCol, stopCol, "Unknown option: $name. Expected one of: ${OPTIONS.keys.joinToString(", ")}"),
            )
            return
        }
        val allowed = OPTIONS[name]
        if (!allowed.isNullOrEmpty() && value !in allowed) {
            addSyntaxError(
                DslSyntaxError(line, startCol, stopCol, "Invalid value for option $name: $value. Expected one of: ${allowed.joinToString(", ")}"),
            )
            return
        }
        if (options.containsKey(name)) {
            addSyntaxError(DslSyntaxError(line, startCol, stopCol, "Duplicate option definition: $name"))
            return
        }
        options[name] = value
    }

    fun addPacket(packet: Packet) {
        if (packetMaps.containsKey(packet.name)) {
            addSyntaxError(
                DslSyntaxError(packet.line, packet.startCol, packet.stopCol, "Duplicate packet definition: ${packet.name}"),
            )
            return
        }
        packetMaps[packet.name] = packet
        packets.add(packet)
        if (packet.isRoot) {
            val existingRoot = rootPacket
            if (existingRoot != null) {
                addSyntaxError(
                    DslSyntaxError(
                        packet.line, packet.startCol, packet.stopCol,
                        "Root packet already defined: ${existingRoot.name}. New root packet: ${packet.name}",
                    ),
                )
            } else {
                rootPacket = packet
            }
        }
    }

    fun validatePacketField(packet: Packet) {
        for (field in packet.fields) {
            if (field.type in BASIC_TYPES) continue
            if (isFixedStringType(field.type)) continue
            if (metaDataMap.containsKey(field.type) || metaBlockPositions.containsKey(field.type)) continue
            if (field.inerObject != null) {
                validatePacketField(field.inerObject)
                continue
            }
            if (packetMaps.containsKey(field.type)) continue
            if (field.type == "match") continue
            addSyntaxError(
                DslSyntaxError(field.line, field.startCol, field.stopCol, "Unknown field type: ${field.type} in packet ${packet.name}"),
            )
        }
    }

    fun validatePacket(packet: Packet) {
        val seen = mutableSetOf<String>()
        val fieldNames = packet.fields.map { it.name }.toSet()
        for (field in packet.fields) {
            if (field.name in seen) {
                addSyntaxError(
                    DslSyntaxError(field.line, field.startCol, field.stopCol, "Duplicate field name: ${field.name} in packet ${packet.name}"),
                )
            } else {
                seen.add(field.name)
            }
            if (field.type == "match") {
                if (field.matchType != null && field.matchType !in fieldNames) {
                    addSyntaxError(
                        DslSyntaxError(
                            field.matchKeyLine, field.matchKeyCol,
                            field.matchKeyCol + (field.matchType?.length ?: 1),
                            "Unknown match key: ${field.matchType} in packet ${packet.name}",
                        ),
                    )
                }
                val keys = mutableSetOf<String>()
                field.matchPairs.forEach { pair ->
                    if (pair.key in keys) {
                        addSyntaxError(
                            DslSyntaxError(
                                pair.line, pair.startCol, pair.stopCol,
                                "Duplicate match key: ${pair.key} in field ${field.name} of packet ${packet.name}",
                            ),
                        )
                    } else {
                        if (pair.value !in packetMaps) {
                            addSyntaxError(
                                DslSyntaxError(
                                    pair.line, pair.startCol, pair.stopCol,
                                    "Unknown match value: ${pair.value} in field ${field.name} of packet ${packet.name}",
                                ),
                            )
                        }
                        keys.add(pair.key)
                    }
                }
            }
            if (field.lengthOfField != null && field.lengthOfField !in fieldNames) {
                addSyntaxError(
                    DslSyntaxError(
                        field.line, field.startCol, field.stopCol,
                        "Unknown lengthOf target: ${field.lengthOfField} in packet ${packet.name}",
                    ),
                )
            }
            field.inerObject?.let { validatePacket(it) }
        }
    }

    fun validate() {
        for (packet in packets) {
            validatePacket(packet)
            validatePacketField(packet)
        }
        for (meta in metaDataMap.values) {
            validateMetaData(meta)
        }
    }

    fun validateMetaData(meta: MetaData?, visited: MutableSet<String> = mutableSetOf()) {
        if (meta == null) return
        if (meta.type in BASIC_TYPES || isFixedStringType(meta.type)) return
        if (meta.type in visited) {
            addSyntaxError(DslSyntaxError(meta.line, meta.startCol, meta.stopCol, "Circular metadata reference: ${meta.type}"))
            return
        }
        visited.add(meta.type)
        // MetaData 块名本身即合法复合类型
        if (metaBlockPositions.containsKey(meta.type)) return
        val next = metaDataMap[meta.type]
        if (next != null) {
            validateMetaData(next, visited)
        } else {
            addSyntaxError(DslSyntaxError(meta.line, meta.startCol, meta.stopCol, "Invalid metadata definition: ${meta.type}"))
        }
    }

    fun getMetaDataType(name: String): String? {
        val meta = metaDataMap[name] ?: return null
        return resolveBasicType(meta, mutableSetOf(name))
    }

    private fun resolveBasicType(meta: MetaData, visited: MutableSet<String>): String? {
        if (meta.type in BASIC_TYPES || isFixedStringType(meta.type)) return meta.type
        if (meta.type in visited) return null
        visited.add(meta.type)
        val next = metaDataMap[meta.type] ?: return null
        return resolveBasicType(next, visited)
    }
}
