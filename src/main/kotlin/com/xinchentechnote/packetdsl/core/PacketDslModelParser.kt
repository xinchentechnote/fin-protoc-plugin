package com.xinchentechnote.packetdsl.core

import com.xinchentechnote.packetdsl.antlr.PacketDslLexer
import com.xinchentechnote.packetdsl.antlr.PacketDslParser
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import org.antlr.v4.runtime.Token

/** ANTLR parse tree -> [BinaryModel],与 VSCode 版 PacketDslModelParser 一一对应。 */
class PacketDslModelParser {
    private val model = BinaryModel()

    fun visitPacket(ctx: PacketDslParser.PacketContext): BinaryModel {
        // 顺序敏感: MetaData 须先于 packet 注册,packet 字段才能解析复合类型
        for (metaDef in ctx.metaDataDefinition()) {
            visitMetaDataDefinition(metaDef)
        }
        for (optDef in ctx.optionDefinition()) {
            for (opt in optDef.optionDeclaration()) {
                val name = opt.IDENTIFIER().text
                val value = opt.value().text
                val start = opt.start
                val width = spanWidth(start, opt.stop)
                model.addOption(name, value, start.line, start.charPositionInLine, start.charPositionInLine + width)
            }
        }
        for (pktDef in ctx.packetDefinition()) {
            visitPacketDefinition(pktDef)
        }
        model.validate()
        return model
    }

    fun visitPacketDefinition(ctx: PacketDslParser.PacketDefinitionContext): BinaryModel {
        val name = ctx.IDENTIFIER().text
        val isRoot = ctx.ROOT() != null
        val fields = mutableListOf<Field>()
        val matchFields = mutableMapOf<String, MutableList<MatchPair>>()
        var seenLengthOfField = false

        for (fctxwa in ctx.fieldDefinitionWithAttribute()) {
            val fctx = fctxwa.fieldDefinition()
            val field = visitFieldDefinition(fctx) ?: continue
            for (fwa in fctxwa.fieldAttribute()) {
                fwa.lengthOfAttribute()?.let { field.lengthOfField = it.from?.text }
                fwa.calculatedFromAttribute()?.let { field.checkSumType = it.from?.text }
                fwa.paddingAttribute()?.let { field.paddingAttr = it.padding?.text }
                fwa.tagAttribute()?.DIGITS()?.text?.let { field.tag = it.toIntOrNull() }
            }
            if (field.lengthOfField != null) {
                if (!isRoot) {
                    model.addSyntaxError(
                        DslSyntaxError(field.line, field.startCol, field.stopCol, "LengthOfField can only be declared in the root packet"),
                    )
                } else if (seenLengthOfField) {
                    model.addSyntaxError(DslSyntaxError(field.line, field.startCol, field.stopCol, "Duplicate LengthOfField declaration"))
                } else {
                    seenLengthOfField = true
                }
            }
            fields.add(field)
            if (field.type == "match") {
                matchFields.getOrPut(field.name) { mutableListOf() }.addAll(field.matchPairs)
            }
        }
        val nameToken = ctx.IDENTIFIER().symbol
        val pkt = Packet(name, isRoot, fields, matchFields, nameToken.line, nameToken.charPositionInLine, nameToken.charPositionInLine + name.length)
        model.addPacket(pkt)
        return model
    }

    fun visitFieldDefinition(ctx: PacketDslParser.FieldDefinitionContext): Field? {
        val field: Field
        val nameToken: Token?
        when (ctx) {
            is PacketDslParser.ObjectFieldContext -> {
                val ftype = ctx.ftype.text
                // 解析声明类型(meta 名 / packet 名),fname 为字段名
                val name = ctx.fname?.text ?: ftype
                val isRepeat = ctx.REPEAT() != null
                val type = model.getMetaDataType(ftype) ?: ftype
                field = Field(name, type, isRepeat = isRepeat)
                nameToken = ctx.fname ?: ctx.ftype
                field.declaredType = ftype
                field.typeLine = ctx.ftype.line
                field.typeCol = ctx.ftype.charPositionInLine
            }
            is PacketDslParser.InerObjectFieldContext -> {
                field = visitInerObjectField(ctx)
                nameToken = ctx.inerObjectDeclaration().IDENTIFIER().symbol
            }
            is PacketDslParser.LengthFieldContext -> {
                field = visitLengthField(ctx)
                nameToken = ctx.lengthFieldDeclaration().name
            }
            is PacketDslParser.CheckSumFieldContext -> {
                field = visitCheckSumField(ctx)
                nameToken = ctx.checkSumFieldDeclaration().name
            }
            is PacketDslParser.MetaFieldContext -> {
                field = visitMetaDataDeclaration(ctx.metaDataDeclaration())
                nameToken = ctx.metaDataDeclaration().name
                if (ctx.REPEAT() != null) field.isRepeat = true
            }
            is PacketDslParser.MatchFieldContext -> {
                field = visitMatchFieldDeclaration(ctx.matchFieldDeclaration())
                nameToken = ctx.matchFieldDeclaration().matchName
                val matchKeyToken = ctx.matchFieldDeclaration().matchKey
                field.matchKeyLine = matchKeyToken.line
                field.matchKeyCol = matchKeyToken.charPositionInLine
            }
            else -> {
                model.addSyntaxError(
                    DslSyntaxError(ctx.start.line, ctx.start.charPositionInLine, ctx.start.charPositionInLine + 1, "Unknown FieldDefinitionContext type: ${ctx.javaClass.simpleName}"),
                )
                return null
            }
        }
        nameToken?.let {
            field.nameLine = it.line
            field.nameCol = it.charPositionInLine
        }
        field.line = ctx.start.line
        field.startCol = ctx.start.charPositionInLine
        field.stopCol = ctx.start.charPositionInLine + spanWidth(ctx.start, ctx.stop)
        return field
    }

    fun visitLengthField(ctx: PacketDslParser.LengthFieldContext): Field {
        val lfd = ctx.lengthFieldDeclaration()
        val name = lfd.name.text ?: ""
        val typeText = lfd.type()?.text ?: name
        val lengthOfField = lfd.lengthOfAttribute().from?.text ?: ""
        val doc = lfd.STRING_LITERAL()?.text?.removeSurrounding("`") ?: ""
        val baseType = model.getMetaDataType(typeText) ?: typeText
        return Field(name, baseType, lengthOfField, doc = doc)
    }

    fun visitCheckSumField(ctx: PacketDslParser.CheckSumFieldContext): Field {
        val cfd = ctx.checkSumFieldDeclaration()
        val name = cfd.name.text ?: ""
        val typeText = cfd.type()?.text ?: name
        val checkSumType = cfd.calculatedFromAttribute().from?.text ?: ""
        val doc = cfd.STRING_LITERAL()?.text?.removeSurrounding("`") ?: ""
        val baseType = model.getMetaDataType(typeText) ?: typeText
        return Field(name, baseType, doc = doc, checkSumType = checkSumType)
    }

    fun visitInerObjectField(ctx: PacketDslParser.InerObjectFieldContext): Field {
        val decl = ctx.inerObjectDeclaration()
        val name = decl.IDENTIFIER().text
        val isRepeat = ctx.REPEAT() != null
        val subFields = mutableListOf<Field>()
        for (sub in decl.fieldDefinition()) {
            val field = visitFieldDefinition(sub) ?: continue
            subFields.add(field)
        }
        val pkt = Packet(name, false, subFields)
        return Field(name, "", isRepeat = isRepeat, inerObject = pkt)
    }

    fun visitMetaDataDeclaration(ctx: PacketDslParser.MetaDataDeclarationContext): Field {
        val name = ctx.name.text ?: ""
        val typeText = ctx.type()?.text ?: name
        val doc = ctx.STRING_LITERAL()?.text?.removeSurrounding("`") ?: ""
        val baseType = model.getMetaDataType(typeText) ?: typeText
        return Field(name, baseType, doc = doc)
    }

    fun visitMatchFieldDeclaration(ctx: PacketDslParser.MatchFieldDeclarationContext): Field {
        val name = ctx.matchName.text ?: ""
        val matchKey = ctx.matchKey.text ?: ""
        val pairs = mutableListOf<MatchPair>()
        for (pair in ctx.matchPair()) {
            pairs.addAll(visitMatchPair(pair))
        }
        return Field(name, "match", matchType = matchKey, matchPairs = pairs)
    }

    fun visitMatchPair(ctx: PacketDslParser.MatchPairContext): List<MatchPair> {
        val value = ctx.IDENTIFIER().text
        val pairs = mutableListOf<MatchPair>()
        val valueToken = ctx.IDENTIFIER().symbol
        fun addPair(key: String, keyToken: Token?) {
            val (line, startCol, stopCol) = parsePosition(keyToken)
            pairs.add(MatchPair(key, value, line, startCol, stopCol, valueToken.line, valueToken.charPositionInLine))
        }
        ctx.DIGITS()?.let { addPair(it.text, it.symbol) }
        ctx.STRING()?.let { addPair(it.text, it.symbol) }
        ctx.list()?.let { list ->
            for (d in list.DIGITS()) addPair(d.text, d.symbol)
            for (s in list.STRING()) addPair(s.text, s.symbol)
        }
        return pairs
    }

    private fun parsePosition(symbol: Token?): Triple<Int, Int, Int> {
        if (symbol == null) return Triple(0, 0, 0)
        val line = symbol.line
        val startIndex = symbol.charPositionInLine
        val stopIndex = startIndex + (symbol.stopIndex - symbol.startIndex + 1)
        return Triple(line, startIndex, stopIndex)
    }

    fun visitMetaDataDefinition(ctx: PacketDslParser.MetaDataDefinitionContext) {
        val nameToken = ctx.IDENTIFIER()?.symbol
        if (nameToken != null) {
            model.addMetaBlock(
                ctx.IDENTIFIER().text,
                nameToken.line,
                nameToken.charPositionInLine,
                nameToken.charPositionInLine + (nameToken.text?.length ?: 0),
            )
        }
        for (dec in ctx.metaDataDeclaration()) {
            addMetaData(dec.name, dec.type()?.text ?: "", dec.STRING_LITERAL()?.text, dec.start, dec.stop)
        }
        for (ref in ctx.refMetaDataDeclaration()) {
            addMetaData(ref.name, ref.typ?.text ?: "", ref.STRING_LITERAL()?.text, ref.start, ref.stop, ref.typ)
        }
    }

    private fun addMetaData(nameToken: Token, type: String, docLiteral: String?, start: Token, stop: Token?, typeToken: Token? = null) {
        val metadata = MetaData(
            name = nameToken.text ?: "",
            type = type,
            basicType = type,
            description = docLiteral?.removeSurrounding("`") ?: "",
            line = start.line,
            startCol = start.charPositionInLine,
            stopCol = start.charPositionInLine + spanWidth(start, stop),
            nameLine = nameToken.line,
            nameCol = nameToken.charPositionInLine,
            typeLine = typeToken?.line ?: 0,
            typeCol = typeToken?.charPositionInLine ?: 0,
        )
        model.addMetaData(metadata)
    }
}

/** token 在同一行内的列区间宽度(跨行元素按起始行近似,与 VSCode 版一致)。 */
internal fun spanWidth(start: Token, stop: Token?): Int {
    if (stop == null) return start.text?.length ?: 1
    return stop.stopIndex - start.startIndex + 1
}

fun parsePacketDsl(text: String): BinaryModel {
    val inputStream = CharStreams.fromString(text)
    val lexer = PacketDslLexer(inputStream)
    val tokenStream = CommonTokenStream(lexer)
    val parser = PacketDslParser(tokenStream)
    parser.removeErrorListeners()
    val listener = SyntaxErrorCollector()
    parser.addErrorListener(listener)
    val tree = parser.packet()
    val visitor = PacketDslModelParser()
    val binModel = visitor.visitPacket(tree)
    listener.errors.forEach { binModel.syntaxErrors.add(it) }
    return binModel
}
