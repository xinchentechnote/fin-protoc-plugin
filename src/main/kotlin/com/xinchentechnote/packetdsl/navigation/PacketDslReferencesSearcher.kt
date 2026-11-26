package com.xinchentechnote.packetdsl.navigation

import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiReference

import com.intellij.psi.search.searches.ReferencesSearch
import com.intellij.util.Processor
import com.intellij.util.QueryExecutor
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.annotator.PacketDslModels
import com.xinchentechnote.packetdsl.core.ReferenceKind
import com.xinchentechnote.packetdsl.core.collectReferences
import com.xinchentechnote.packetdsl.psi.PacketDslNamedElement

/**
 * ReferencesSearch 查询器(移植自 VSCode 版 collectReferences):
 * 用核心模型生成定义元素的全部出现位置(含 match 分派值、@lengthOf/@calculatedFrom 参数),
 * 包装为 [PacketDslModelReference] 供查找用法 / 高亮 / 重命名使用。
 */
class PacketDslReferencesSearcher : QueryExecutor<PsiReference, ReferencesSearch.SearchParameters> {
    override fun execute(
        parameters: ReferencesSearch.SearchParameters,
        consumer: Processor<in PsiReference>,
    ): Boolean {
        val target = parameters.elementToSearch
        if (target !is PacketDslNamedElement) return true // 未处理,交由其它查询器
        val name = target.name ?: return true
        if (!com.xinchentechnote.packetdsl.core.isValidIdentifier(name)) return true
        val project = parameters.project

        // 目标所在文件(含跨文件时目标文件本身)
        val files = mutableListOf<PacketDslFile>()
        (target.containingFile as? PacketDslFile)?.let { files.add(it) }
        for (f in PacketDslWorkspace.dslFiles(project)) {
            if (files.none { it == f }) files.add(f)
        }

        val targetNameOffset = target.nameIdentifier?.textOffset ?: -1
        for (f in files) {
            if (!inScope(parameters.effectiveSearchScope, f)) continue
            val document = f.viewProvider.document ?: continue
            val model = PacketDslModels.getModel(f)
            val declLine = document.getLineNumber(target.textOffset) + 1
            val spans = collectReferences(model, f.text, name, declLine)
            for (span in spans) {
                val offset = PacketDslResolver.offsetFor(document, span.line, span.col) ?: continue
                if (span.kind == ReferenceKind.DECLARATION) continue // 声明处由重命名/框架单独处理
                if (offset == targetNameOffset) continue
                val leaf = f.findElementAt(offset) ?: continue
                if (leaf.text != name) continue
                consumer.process(
                    PacketDslModelReference(
                        leaf,
                        target,
                        name,
                        TextRange(0, name.length),
                    ),
                )
            }
        }
        return true
    }

    private fun inScope(scope: com.intellij.psi.search.SearchScope, file: PacketDslFile): Boolean {
        val vf = file.virtualFile ?: return false
        return scope.contains(vf)
    }
}
