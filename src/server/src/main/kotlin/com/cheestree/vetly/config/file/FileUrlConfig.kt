package com.cheestree.vetly.config.file

import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object FileUrlConfig {
    private lateinit var bucketName: String

    private var localUrl: String? = null

    fun initialize(bucketName: String, localUrl: String? = null) {
        FileUrlConfig.bucketName = bucketName
        FileUrlConfig.localUrl = localUrl?.trimEnd('/')
    }

    fun buildPublicUrl(path: String): String {
        val normalized = path.removePrefix("/")
        val encoded = URLEncoder.encode(normalized, StandardCharsets.UTF_8.name())
        return localUrl?.let { "$it/$encoded" } ?: "https://firebasestorage.googleapis.com/v0/b/$bucketName/o/$encoded?alt=media"
    }
}
