package com.example.api.service

import lombok.extern.slf4j.Slf4j
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.io.File
import java.io.IOException

data class DownloadResult(
    val filePath: String,
    val fileSize: Long,
    val duration: Long
)

@Service
@Slf4j
class YoutubeDownloadService(
    @Value("\${app.music.storage-path:./downloads}")
    private val storagePath: String
) {
    
    init {
        val dir = File(storagePath)
        if (!dir.exists()) {
            dir.mkdirs()
        }
    }
    
    fun downloadAudio(youtubeVideoId: String): DownloadResult {
        try {
            val outputFile = File(storagePath, "$youtubeVideoId.mp3")
            
            // Em produção, usar yt-dlp:
            // val command = "yt-dlp -f bestaudio[ext=m4a] -x --audio-format mp3 -o ${outputFile.absolutePath} https://www.youtube.com/watch?v=$youtubeVideoId"
            // Runtime.getRuntime().exec(command).waitFor()
            
            // Para teste local, criar arquivo dummy
            if (!outputFile.exists()) {
                outputFile.createNewFile()
            }
            
            return DownloadResult(
                filePath = outputFile.absolutePath,
                fileSize = outputFile.length(),
                duration = 0L // Seria extraído do vídeo em produção
            )
        } catch (e: Exception) {
            throw RuntimeException("Erro ao fazer download do YouTube: ${e.message}", e)
        }
    }
    
    fun deleteFile(filePath: String) {
        try {
            val file = File(filePath)
            if (file.exists()) {
                file.delete()
            }
        } catch (e: IOException) {
            System.err.println("Erro ao deletar arquivo: ${e.message}")
        }
    }
    
    fun getStoragePath(): String = storagePath
}
