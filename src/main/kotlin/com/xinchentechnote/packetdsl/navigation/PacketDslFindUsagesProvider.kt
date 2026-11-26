package com.xinchentechnote.packetdsl.navigation

import com.intellij.lang.cacheBuilder.WordsScanner
import com.intellij.lang.findUsages.FindUsagesProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNameIdentifierOwner
import com.xinchentechnote.packetdsl.psi.PacketDslElementTypes
import com.xinchentechnote.packetdsl.psi.PacketDslNamedElement

class PacketDslFindUsagesProvider : FindUsagesProvider {
    override fun getWordsScanner(): WordsScanner? = null

    override fun canFindUsagesFor(psiElement: PsiElement): Boolean =
        psiElement is PacketDslNamedElement

    override fun getHelpId(psiElement: PsiElement): String? = null

    override fun getType(element: PsiElement): String =
        (element as? PacketDslNamedElement)?.let { named ->
            val rule = named.node.elementType
            when {
                rule == PacketDslElementTypes.ruleByName("packetDefinition") -> "packet"
                rule == PacketDslElementTypes.ruleByName("metaDataDefinition") -> "MetaData 块"
                rule == PacketDslElementTypes.ruleByName("metaDataDeclaration") -> "MetaData 字段"
                rule == PacketDslElementTypes.ruleByName("refMetaDataDeclaration") -> "MetaData 字段"
                rule == PacketDslElementTypes.ruleByName("lengthFieldDeclaration") -> "长度字段"
                rule == PacketDslElementTypes.ruleByName("checkSumFieldDeclaration") -> "校验字段"
                rule == PacketDslElementTypes.ruleByName("matchFieldDeclaration") -> "match 字段"
                rule == PacketDslElementTypes.ruleByName("inerObjectDeclaration") -> "内嵌对象"
                rule == PacketDslElementTypes.ruleByName("matchPair") -> "match 分派"
                else -> "字段"
            }
        } ?: "字段"

    override fun getDescriptiveName(element: PsiElement): String =
        (element as? PsiNameIdentifierOwner)?.name ?: element.text

    override fun getNodeText(element: PsiElement, useFullName: Boolean): String =
        (element as? PsiNameIdentifierOwner)?.name ?: element.text
}
