package com.xinchentechnote.packetdsl.editor

import com.intellij.lang.BracePair
import com.intellij.lang.PairedBraceMatcher
import com.intellij.psi.PsiFile
import com.intellij.psi.tree.IElementType
import com.xinchentechnote.packetdsl.psi.PacketDslElementTypes

class PacketDslPairedBraceMatcher : PairedBraceMatcher {
    private val pairs = arrayOf(
        BracePair(PacketDslElementTypes.LBRACE, PacketDslElementTypes.RBRACE, true),
        BracePair(PacketDslElementTypes.LBRACKET, PacketDslElementTypes.RBRACKET, false),
    )

    override fun getPairs(): Array<BracePair> = pairs

    override fun isPairedBracesAllowedBeforeType(lbraceType: IElementType, contextType: IElementType?): Boolean = true

    override fun getCodeConstructStart(file: PsiFile, openingBraceOffset: Int): Int = openingBraceOffset
}
