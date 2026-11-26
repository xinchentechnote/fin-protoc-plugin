package com.xinchentechnote.packetdsl.navigation

import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiManager
import com.intellij.psi.search.FilenameIndex
import com.intellij.psi.search.GlobalSearchScope
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.annotator.PacketDslModels
import com.xinchentechnote.packetdsl.core.DefinitionKind
import com.xinchentechnote.packetdsl.core.resolveDefinition
import com.xinchentechnote.packetdsl.psi.PacketDslNamedElement
import com.intellij.openapi.editor.Document

/**
 * 工作区级名称解析与工具函数(移植自 VSCode 版 WorkspaceIndex 的导航职责)。
 * 校验保持单文件严格语义(ADR-3),索引只服务于导航。
 */
object PacketDslWorkspace {
    fun dslFiles(project: Project): List<PacketDslFile> {
        val psiManager = PsiManager.getInstance(project)
        val scope = GlobalSearchScope.projectScope(project)
        val files = FilenameIndex.getAllFilesByExt(project, "pdsl", scope) +
            FilenameIndex.getAllFilesByExt(project, "dsl", scope)
        return files.mapNotNull { psiManager.findFile(it) as? PacketDslFile }
    }

    /**
     * 当前文件解析不到时,在工作区其它 pdsl/dsl 文件中查找同名 packet / MetaData。
     */
    fun resolveInWorkspace(project: Project, word: String, exclude: PacketDslFile?): PsiElement? {
        for (file in dslFiles(project)) {
            if (file == exclude) continue
            val document = file.viewProvider.document ?: continue
            val target = PacketDslResolver.globalLookup(file, word) ?: continue
            return PacketDslResolver.elementFor(file, document, target)
        }
        return null
    }
}

object PacketDslResolver {
    /** 偏移处指向的"名字所属定义元素"(重命名目标)。 */
    fun elementFor(file: PacketDslFile, offset: Int): PsiElement? {
        val leaf = file.findElementAt(offset) ?: return null
        // 从叶子向上找名字 token 正是该叶子的命名元素
        var element: PsiElement? = leaf
        while (element != null) {
            if (element is PacketDslNamedElement && element.nameIdentifier === leaf) return element
            element = element.parent
        }
        return leaf
    }

    fun elementFor(file: PacketDslFile, document: Document, target: com.xinchentechnote.packetdsl.core.DefinitionTarget): PsiElement? {
        val offset = offsetFor(document, target.line, target.col) ?: return null
        return elementFor(file, offset)
    }

    /** 全局名字精确查找(packet / MetaData 块 / MetaData 成员),不按光标所在 packet 优先。 */
    fun globalLookup(file: PacketDslFile, word: String): com.xinchentechnote.packetdsl.core.DefinitionTarget? {
        val model = PacketDslModels.getModel(file)
        val meta = model.metaDataMap[word]
        if (meta != null) {
            return com.xinchentechnote.packetdsl.core.DefinitionTarget(DefinitionKind.META, meta.name, meta.nameLine, meta.nameCol, meta.type)
        }
        val block = model.metaBlockPositions[word]
        if (block != null) {
            return com.xinchentechnote.packetdsl.core.DefinitionTarget(DefinitionKind.META_BLOCK, word, block.line, block.col, "MetaData")
        }
        val pkt = model.packetMaps[word]
        if (pkt != null) {
            return com.xinchentechnote.packetdsl.core.DefinitionTarget(DefinitionKind.PACKET, pkt.name, pkt.line, pkt.startCol, "packet")
        }
        return null
    }

    fun offsetFor(document: Document, line: Int, col: Int): Int? {
        if (line - 1 >= document.lineCount) return null
        return document.getLineStartOffset(line - 1) + col
    }
}

/**
 * 把光标下的词解析为定义目标(优先当前文件,再回退工作区)。
 */
fun resolveTarget(file: PacketDslFile, word: String, line: Int): com.xinchentechnote.packetdsl.core.DefinitionTarget? {
    val model = PacketDslModels.getModel(file)
    return resolveDefinition(model, word, line) ?: run {
        for (other in PacketDslWorkspace.dslFiles(file.project)) {
            if (other == file) continue
            PacketDslResolver.globalLookup(other, word)?.let { return it }
        }
        null
    }
}
