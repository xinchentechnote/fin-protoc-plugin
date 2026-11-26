package com.xinchentechnote.packetdsl.native

import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Platform
import com.sun.jna.Pointer
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import kotlin.io.path.createParentDirectories

/**
 * fin-protoc 共享库(cgo c-shared)加载器。
 * 资源按平台提取到 ~/.protoc/lib 并通过 JNA 加载;缺失时 [available] 为 false 并优雅降级。
 * 注意: macOS 下未随包分发 dylib,当前不可用(编译走 CLI,格式化走内置 ANTLR 格式化器)。
 */
object NativeLoader {
    private fun libFileName(): String = when {
        Platform.isWindows() -> "libpacketdsl.dll"
        Platform.isMac() -> "libpacketdsl.dylib"
        else -> "libpacketdsl.so"
    }

    /** 把资源提取到 ~/.protoc/lib 并返回目录;无资源时返回 null。 */
    private fun ensureExtracted(): Path? {
        val userHome = System.getProperty("user.home")
        val targetPath = Path.of(userHome, ".protoc", "lib")
        val name = libFileName()
        val targetFile = targetPath.resolve(name)
        if (!Files.exists(targetFile)) {
            val resource = NativeLoader::class.java.getResourceAsStream("/lib/$name") ?: return null
            targetFile.createParentDirectories()
            resource.use { Files.copy(it, targetFile, StandardCopyOption.REPLACE_EXISTING) }
        }
        return targetPath
    }

    val available: Boolean by lazy {
        try {
            extractAndLoad()
            true
        } catch (t: Throwable) {
            false
        }
    }

    private fun extractAndLoad(): FinProtocLibrary {
        val dir = ensureExtracted() ?: error("bundled native library missing for OS type ${Platform.getOSType()}")
        System.setProperty("jna.library.path", dir.toString())
        return FinProtocLibrary.INSTANCE
    }

    /** 格式化 DSL;原生库不可用时返回 null。 */
    fun formatPacketDsl(dsl: String): String? {
        if (!available) return null
        return try {
            FinProtocLibrary.INSTANCE.FormatPacketDslExport(dsl)?.getString(0)
        } catch (t: Throwable) {
            null
        }
    }
}

interface FinProtocLibrary : Library {
    // C: extern char* FormatPacketDslExport(char* dsl);
    fun FormatPacketDslExport(dsl: String): Pointer?

    // C: extern void CompilePacketDslExport(char* dsl, char* output, unsigned int lang);
    fun CompilePacketDslExport(dsl: String, output: String, lang: Int)

    companion object {
        val INSTANCE: FinProtocLibrary by lazy {
            Native.load("packetdsl", FinProtocLibrary::class.java)
        }
    }
}
