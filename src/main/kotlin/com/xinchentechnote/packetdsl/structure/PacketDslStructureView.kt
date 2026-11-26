package com.xinchentechnote.packetdsl.structure

import com.intellij.icons.AllIcons
import com.intellij.ide.structureView.StructureViewBuilder
import com.intellij.ide.structureView.StructureViewModel
import com.intellij.ide.structureView.StructureViewModelBase
import com.intellij.ide.structureView.StructureViewTreeElement
import com.intellij.ide.structureView.TreeBasedStructureViewBuilder
import com.intellij.ide.util.treeView.smartTree.SortableTreeElement
import com.intellij.lang.PsiStructureViewFactory
import com.intellij.navigation.ItemPresentation
import com.intellij.navigation.NavigationItem
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.fileEditor.OpenFileDescriptor
import com.intellij.psi.PsiFile
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.annotator.PacketDslModels
import com.xinchentechnote.packetdsl.core.FlatSymbol
import com.xinchentechnote.packetdsl.core.SymbolKind
import com.xinchentechnote.packetdsl.core.buildDocumentSymbols
import com.xinchentechnote.packetdsl.navigation.PacketDslResolver
import javax.swing.Icon

/** 大纲视图(移植自 VSCode 版 buildDocumentSymbols)。 */
class PacketDslStructureViewFactory : PsiStructureViewFactory {
    override fun getStructureViewBuilder(file: PsiFile): StructureViewBuilder =
        object : TreeBasedStructureViewBuilder() {
            override fun createStructureViewModel(editor: Editor?): StructureViewModel =
                StructureViewModelBase(file, editor, PacketDslStructureRootElement(file as PacketDslFile))

            override fun isRootNodeShown(): Boolean = false
        }
}

/** 根元素: value 为 PsiFile,children 为顶层 packet / MetaData / options。 */
private class PacketDslStructureRootElement(private val file: PacketDslFile) : StructureViewTreeElement {
    private val symbols: List<FlatSymbol> = buildDocumentSymbols(PacketDslModels.getModel(file), file.text)

    override fun getValue(): Any = file

    override fun getPresentation(): ItemPresentation = object : ItemPresentation {
        override fun getPresentableText(): String = file.name
        override fun getLocationString(): String? = null
        override fun getIcon(unused: Boolean): Icon = AllIcons.Nodes.Package
    }

    override fun getChildren(): Array<StructureViewTreeElement> =
        symbols.map { PacketDslSymbolElement(file, it) }.toTypedArray()
}

private class PacketDslSymbolElement(
    private val file: PacketDslFile,
    private val sym: FlatSymbol,
) : StructureViewTreeElement, SortableTreeElement, NavigationItem {
    override fun getValue(): Any = sym

    override fun getAlphaSortKey(): String = sym.name

    override fun getPresentation(): ItemPresentation = object : ItemPresentation {
        override fun getPresentableText(): String = sym.name
        override fun getLocationString(): String? = sym.detail
        override fun getIcon(unused: Boolean): Icon = iconFor(sym.kind)
    }

    @Suppress("UNCHECKED_CAST")
    override fun getChildren(): Array<StructureViewTreeElement> =
        sym.children.map { PacketDslSymbolElement(file, it) }.toTypedArray()

    override fun getName(): String = sym.name

    override fun canNavigate(): Boolean = file.virtualFile != null

    override fun canNavigateToSource(): Boolean = canNavigate()

    override fun navigate(requestFocus: Boolean) {
        val vf = file.virtualFile ?: return
        val document = file.viewProvider.document ?: return
        val offset = PacketDslResolver.offsetFor(document, sym.line, sym.col) ?: return
        OpenFileDescriptor(file.project, vf, offset).navigate(requestFocus)
    }
}

private fun iconFor(kind: SymbolKind): Icon = when (kind) {
    SymbolKind.PACKET -> AllIcons.Nodes.Class
    SymbolKind.METADATA -> AllIcons.Nodes.Interface
    SymbolKind.MATCH -> AllIcons.Nodes.Enum
    SymbolKind.MATCH_PAIR -> AllIcons.Nodes.Enum
    SymbolKind.INNER_OBJECT -> AllIcons.Nodes.Class
    SymbolKind.OPTIONS -> AllIcons.Nodes.ConfigFolder
    else -> AllIcons.Nodes.Field
}
