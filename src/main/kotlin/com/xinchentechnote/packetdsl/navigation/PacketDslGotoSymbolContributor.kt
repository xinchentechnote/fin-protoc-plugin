package com.xinchentechnote.packetdsl.navigation

import com.intellij.icons.AllIcons
import com.intellij.navigation.ChooseByNameContributor
import com.intellij.navigation.ItemPresentation
import com.intellij.navigation.NavigationItem
import com.intellij.openapi.editor.Document
import com.intellij.openapi.fileEditor.OpenFileDescriptor
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.xinchentechnote.packetdsl.annotator.PacketDslModels
import com.xinchentechnote.packetdsl.core.FlatSymbol
import com.xinchentechnote.packetdsl.core.SymbolKind
import com.xinchentechnote.packetdsl.core.buildDocumentSymbols
import javax.swing.Icon

/**
 * Ctrl+N / Go to Symbol 的贡献者(移植自 VSCode 版 WorkspaceIndex.searchSymbols):
 * 搜索工作区所有 pdsl/dsl 文件中的 packet / MetaData 块 / MetaData 成员。
 */
class PacketDslGotoSymbolContributor : ChooseByNameContributor {
    private data class Hit(val name: String, val file: VirtualFile, val offset: Int, val kind: SymbolKind)

    private fun search(project: Project, query: String): List<Hit> {
        val hits = mutableListOf<Hit>()
        val q = query.lowercase()
        for (file in PacketDslWorkspace.dslFiles(project)) {
            val vf = file.virtualFile ?: continue
            val document = file.viewProvider.document ?: continue
            val model = PacketDslModels.getModel(file)
            for (sym in buildDocumentSymbols(model, file.text)) {
                collectSym(document, vf, q, sym, hits)
            }
        }
        return hits
    }

    private fun collectSym(document: Document, vf: VirtualFile, q: String, sym: FlatSymbol, hits: MutableList<Hit>) {
        if (q.isEmpty() || sym.name.lowercase().contains(q)) {
            PacketDslResolver.offsetFor(document, sym.line, sym.col)?.let { offset ->
                hits.add(Hit(sym.name, vf, offset, sym.kind))
            }
        }
        for (child in sym.children) {
            if (q.isEmpty() || child.name.lowercase().contains(q)) {
                PacketDslResolver.offsetFor(document, child.line, child.col)?.let { offset ->
                    hits.add(Hit(child.name, vf, offset, child.kind))
                }
            }
        }
    }

    override fun getNames(project: Project, includeNonProjectItems: Boolean): Array<String> =
        search(project, "").map { it.name }.distinct().toTypedArray()

    override fun getItemsByName(
        name: String,
        pattern: String,
        project: Project,
        includeNonProjectItems: Boolean,
    ): Array<NavigationItem> =
        search(project, name.lowercase())
            .filter { it.name == name }
            .map { hit -> PacketDslNavigationItem(project, hit.file, hit.offset, hit.name, hit.kind) }
            .toTypedArray()
}

class PacketDslNavigationItem(
    private val project: Project,
    private val file: VirtualFile,
    private val offset: Int,
    private val name: String,
    private val kind: SymbolKind,
) : NavigationItem {
    private val presentation = object : ItemPresentation {
        override fun getPresentableText(): String = name
        override fun getLocationString(): String = file.name
        override fun getIcon(unused: Boolean): Icon = iconFor(kind)
    }

    override fun getName(): String = name

    override fun getPresentation(): ItemPresentation = presentation

    override fun canNavigate(): Boolean = true

    override fun canNavigateToSource(): Boolean = true

    override fun navigate(requestFocus: Boolean) {
        OpenFileDescriptor(project, file, offset).navigate(requestFocus)
    }
}

internal fun iconFor(kind: SymbolKind): Icon = when (kind) {
    SymbolKind.PACKET -> AllIcons.Nodes.Class
    SymbolKind.METADATA -> AllIcons.Nodes.Interface
    SymbolKind.MATCH -> AllIcons.Nodes.Enum
    SymbolKind.MATCH_PAIR -> AllIcons.Nodes.Enum
    SymbolKind.INNER_OBJECT -> AllIcons.Nodes.Class
    SymbolKind.OPTIONS -> AllIcons.Nodes.Module
    else -> AllIcons.Nodes.Field
}
