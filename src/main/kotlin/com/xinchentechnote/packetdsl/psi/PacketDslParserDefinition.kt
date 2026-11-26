package com.xinchentechnote.packetdsl.psi

import com.intellij.extapi.psi.ASTWrapperPsiElement
import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.PacketDslLanguage

class PacketDslParserDefinition : ParserDefinition {
    companion object {
        val FILE = IFileElementType(PacketDslLanguage)
        val WHITE_SPACES = TokenSet.create(TokenType.WHITE_SPACE)
        val COMMENTS = TokenSet.create(*PacketDslElementTypes.COMMENTS.toTypedArray())
        val STRINGS = TokenSet.create(*PacketDslElementTypes.STRINGS.toTypedArray())
    }

    override fun createLexer(project: Project?): Lexer = PacketDslLexerAdapter()

    override fun createParser(project: Project?) = PacketDslPsiParser()

    override fun getFileNodeType(): IFileElementType = FILE

    override fun getWhitespaceTokens(): TokenSet = WHITE_SPACES

    override fun getCommentTokens(): TokenSet = COMMENTS

    override fun getStringLiteralElements(): TokenSet = STRINGS

    override fun createElement(node: ASTNode): PsiElement =
        if (node.elementType in NAMED_RULES) PacketDslNamedElement(node) else ASTWrapperPsiElement(node)

    override fun createFile(viewProvider: FileViewProvider) = PacketDslFile(viewProvider)

    private val NAMED_RULES: Set<com.intellij.psi.tree.IElementType> = listOf(
        "packetDefinition", "metaDataDefinition", "metaDataDeclaration", "refMetaDataDeclaration",
        "lengthFieldDeclaration", "checkSumFieldDeclaration", "matchFieldDeclaration",
        "inerObjectDeclaration", "matchPair", "fieldDefinitionWithAttribute",
    ).mapNotNull { PacketDslElementTypes.ruleByName(it) }.toSet()
}
