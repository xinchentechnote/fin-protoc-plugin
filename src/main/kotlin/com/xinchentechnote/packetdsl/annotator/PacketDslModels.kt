package com.xinchentechnote.packetdsl.annotator

import com.intellij.psi.PsiFile
import com.intellij.psi.util.CachedValueProvider
import com.intellij.psi.util.CachedValuesManager
import com.xinchentechnote.packetdsl.PacketDslFile
import com.xinchentechnote.packetdsl.core.BinaryModel
import com.xinchentechnote.packetdsl.core.parsePacketDsl

/**
 * 文档 -> BinaryModel 的按版本缓存。
 * 补全/导航等 Provider 复用同一份解析结果,一次变更只解析一次。
 */
object PacketDslModels {
    fun getModel(file: PsiFile): BinaryModel {
        if (file !is PacketDslFile) return BinaryModel()
        return CachedValuesManager.getCachedValue(file) {
            CachedValueProvider.Result.create(parsePacketDsl(file.text), file)
        }
    }
}
