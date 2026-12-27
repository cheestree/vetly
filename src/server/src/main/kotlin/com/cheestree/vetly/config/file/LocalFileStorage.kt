package com.cheestree.vetly.config.file

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import org.springframework.web.multipart.MultipartFile
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer
import java.nio.file.Files
import java.nio.file.Path
import java.util.UUID

@Configuration
@Profile("dev & local & !prod")
class LocalFileStorage(
    @param:Value("\${app.local.files-directory:build/local-files}") directory: String,
    @param:Value("\${app.local.files-url:http://localhost:8080/api/local-files}") val publicUrl: String,
) : WebMvcConfigurer {
    private val folder = Files.createDirectories(Path.of(directory).toAbsolutePath().normalize())

    override fun addResourceHandlers(registry: ResourceHandlerRegistry) {
        registry.addResourceHandler("/local-files/**").addResourceLocations(folder.toUri().toString())
    }

    fun save(file: MultipartFile, extension: String): String {
        val key = "${UUID.randomUUID()}.$extension"
        file.inputStream.use { Files.copy(it, folder.resolve(key)) }
        return key
    }

    fun delete(key: String): Boolean {
        if (!key.matches(LOCAL_KEY)) return false
        return Files.deleteIfExists(folder.resolve(key))
    }

    private companion object {
        val LOCAL_KEY = Regex("[0-9a-f-]{36}\\.(jpg|png|gif|webp|pdf)")
    }
}
