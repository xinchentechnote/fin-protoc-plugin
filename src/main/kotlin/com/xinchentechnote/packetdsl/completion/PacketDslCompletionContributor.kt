package com.xinchentechnote.packetdsl.completion

import com.intellij.codeInsight.completion.CompletionContributor
import com.intellij.codeInsight.completion.CompletionParameters
import com.intellij.codeInsight.completion.CompletionProvider
import com.intellij.codeInsight.completion.CompletionResultSet
import com.intellij.codeInsight.completion.CompletionType
import com.intellij.codeInsight.completion.InsertionContext
import com.intellij.codeInsight.lookup.LookupElement
import com.intellij.codeInsight.lookup.LookupElementBuilder
import com.intellij.patterns.PlatformPatterns.psiElement
import com.intellij.util.ProcessingContext
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.PacketDslIcons
import com.xinchentechnote.packetdsl.PacketDslLanguage
import com.xinchentechnote.packetdsl.annotator.PacketDslModels
import com.xinchentechnote.packetdsl.core.CompletionKind
import com.xinchentechnote.packetdsl.core.DslCompletionItem
import com.xinchentechnote.packetdsl.core.computeCompletions
import com.xinchentechnote.packetdsl.core.snippetBodies

/**
 * 上下文感知补全(移植自 VSCode 版 PacketDslCompletion):
 * 类型位/字段名位/顶层/块内/属性参数位按纯文本启发式推断。
 */
class PacketDslCompletionContributor : CompletionContributor() {
    init {
        extend(
            CompletionType.BASIC,
            psiElement().withLanguage(PacketDslLanguage),
            object : CompletionProvider<CompletionParameters>() {
                override fun addCompletions(
                    parameters: CompletionParameters,
                    context: ProcessingContext,
                    result: CompletionResultSet,
                ) {
                    val file = parameters.originalFile as? PacketDslFile ?: return
                    val document = file.viewProvider.document ?: return
                    val offset = parameters.offset.coerceIn(0, document.textLength)
                    val textBefore = document.text.substring(0, offset)
                    val model = PacketDslModels.getModel(file)
                    for (item in computeCompletions(textBefore, model)) {
                        result.addElement(toLookupElement(item))
                    }
                }
            },
        )
    }
}

private fun toLookupElement(item: DslCompletionItem): LookupElement {
    val body = snippetBodies[item.label]
    var builder = LookupElementBuilder.create(item.label)
        .withTypeText(item.detail ?: kindLabel(item.kind))
        .withIcon(PacketDslIcons.FILE)
    if (body != null) {
        builder = builder
            .withTailText("  ${item.detail ?: "snippet"}", true)
            .withInsertHandler { ctx, _ -> insertSnippet(ctx, body) }
    }
    return builder
}

/** 无占位符模板环境下的简单多行插入。 */
private fun insertSnippet(ctx: InsertionContext, body: String) {
    val document = ctx.document
    val start = ctx.selectionEndOffset
    val text = body
    document.insertString(start, text)
    ctx.commitDocument()
    // 跳到第一个占位符 ${n:...} 便于直接改写
    val placeholder = Regex("\\$\\{\\d+:([^}]*)\\}").find(text)
    if (placeholder != null) {
        val inner = placeholder.groupValues[1]
        val caret = start + placeholder.range.first + 2 // "${".length
        ctx.editor.caretModel.moveToOffset((caret + inner.length).coerceAtMost(document.textLength))
    }
}

private fun kindLabel(kind: CompletionKind): String = when (kind) {
    CompletionKind.KEYWORD -> "keyword"
    CompletionKind.TYPE -> "type"
    CompletionKind.ATTRIBUTE -> "attribute"
    CompletionKind.METADATA -> "MetaData"
    CompletionKind.PACKET -> "packet"
    CompletionKind.FIELD -> "field"
    CompletionKind.OPTION -> "option"
    CompletionKind.OPTION_VALUE -> "option value"
    CompletionKind.SNIPPET -> "snippet"
}
