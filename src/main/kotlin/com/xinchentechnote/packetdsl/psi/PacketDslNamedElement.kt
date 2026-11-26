package com.xinchentechnote.packetdsl.psi

import com.intellij.extapi.psi.ASTWrapperPsiElement
import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNameIdentifierOwner
import com.intellij.psi.TokenType
import com.intellij.psi.tree.TokenSet
import com.intellij.psi.impl.source.tree.LeafElement

/**
 * 携带名字的规则节点(支持重命名/查找用法的 PsiNameIdentifierOwner)。
 * 名字 token 的提取策略按规则而定(见 [nameNode])。
 */
class PacketDslNamedElement(node: ASTNode) : ASTWrapperPsiElement(node), PsiNameIdentifierOwner {

    override fun getName(): String? = nameIdentifier?.text

    override fun getNameIdentifier(): PsiElement? = nameNode()?.psi

    override fun setName(name: String): PsiElement {
        val leaf = nameNode() as? LeafElement ?: return this
        return leaf.replaceWithText(name).psi
    }

    override fun toString(): String = "PacketDsl:${node.elementType}"

    private fun nameNode(): ASTNode? {
        val n = node
        return when (n.elementType) {
            Rule.PACKET_DEFINITION, Rule.METADATA_DEFINITION, Rule.METADATA_DECLARATION, Rule.INNER_OBJECT_DECL ->
                n.findLeaf(Rule.IDENTIFIER).firstOrNull()
            Rule.REF_METADATA_DECL ->
                n.findLeaf(Rule.IDENTIFIER).lastOrNull()
            Rule.LENGTH_FIELD_DECL, Rule.CHECKSUM_FIELD_DECL ->
                n.findLeaf(Rule.IDENTIFIER).firstOrNull()
            Rule.MATCH_FIELD_DECL ->
                // match <key> as <name>: 第二个直接 IDENTIFIER 为名字
                n.findLeaf(Rule.IDENTIFIER).getOrNull(1)
            Rule.FIELD_WITH_ATTR -> {
                val fieldDef = n.findChildByType(Rule.FIELD_DEFINITION) ?: return null
                // match <key> as <name> { ... }
                fieldDef.findChildByType(Rule.MATCH_FIELD_DECL)?.let { return PacketDslNamedElement(it).nameNode() }
                fieldDef.findChildByType(Rule.LENGTH_FIELD_DECL)?.let { return PacketDslNamedElement(it).nameNode() }
                fieldDef.findChildByType(Rule.CHECKSUM_FIELD_DECL)?.let { return PacketDslNamedElement(it).nameNode() }
                fieldDef.findChildByType(Rule.METADATA_DECLARATION)?.let { return PacketDslNamedElement(it).nameNode() }
                fieldDef.findChildByType(Rule.INNER_OBJECT_DECL)?.let { return PacketDslNamedElement(it).nameNode() }
                // ObjectField: 类型 [名字] — 取最后一个直接 IDENTIFIER(无 fname 时即类型名)
                fieldDef.findLeaf(Rule.IDENTIFIER).lastOrNull()
            }
            Rule.MATCH_PAIR ->
                n.findLeaf(Rule.IDENTIFIER).lastOrNull()
            else -> null
        }
    }

    private fun ASTNode.findLeaf(type: com.intellij.psi.tree.IElementType): List<ASTNode> =
        getChildren(TokenSet.create(type)).toList()

    private object Rule {
        val IDENTIFIER = PacketDslElementTypes.IDENTIFIER
        val PACKET_DEFINITION = PacketDslElementTypes.ruleByName("packetDefinition")!!
        val METADATA_DEFINITION = PacketDslElementTypes.ruleByName("metaDataDefinition")!!
        val METADATA_DECLARATION = PacketDslElementTypes.ruleByName("metaDataDeclaration")!!
        val REF_METADATA_DECL = PacketDslElementTypes.ruleByName("refMetaDataDeclaration")!!
        val LENGTH_FIELD_DECL = PacketDslElementTypes.ruleByName("lengthFieldDeclaration")!!
        val CHECKSUM_FIELD_DECL = PacketDslElementTypes.ruleByName("checkSumFieldDeclaration")!!
        val MATCH_FIELD_DECL = PacketDslElementTypes.ruleByName("matchFieldDeclaration")!!
        val INNER_OBJECT_DECL = PacketDslElementTypes.ruleByName("inerObjectDeclaration")!!
        val MATCH_PAIR = PacketDslElementTypes.ruleByName("matchPair")!!
        val FIELD_WITH_ATTR = PacketDslElementTypes.ruleByName("fieldDefinitionWithAttribute")!!
        val FIELD_DEFINITION = PacketDslElementTypes.ruleByName("fieldDefinition")!!
    }
}
