package com.example.mobile.service

import android.content.Context
import android.os.Environment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class DownloadService(private val context: Context) {
    
    private val musicDirectory: File
        get() {
            val dir = File(
                context.getExternalFilesDir(Environment.DIRECTORY_MUSIC),
                "YoutubeMusic"
            )
            if (!dir.exists()) {
                dir.mkdirs()
            }
            return dir
        }
    
    suspend fun downloadAudio(
        videoUrl: String,
        title: String,
        onProgress: (progress: Int) -> Unit = {}
    ): String = withContext(Dispatchers.IO) {
        // Simular download (em produção, usar yt-dlp ou similar)
        // Por enquanto, criar arquivo dummy
        val fileName = "${title.replace(Regex("[^a-zA-Z0-9._-]"), "_")}.mp3"
        val file = File(musicDirectory, fileName)
        
        // Simular progresso
        for (i in 0..100 step 10) {
            onProgress(i)
            Thread.sleep(100)
        }
        onProgress(100)
        
        // Em produção, fazer download real aqui
        if (!file.exists()) {
            file.createNewFile()
        }
        
        file.absolutePath
    }
    
    fun getDownloadedAudios(): List<File> {
        return musicDirectory.listFiles()?.filter {
            it.isFile && (it.extension == "mp3" || it.extension == "m4a")
        } ?: emptyList()
    }
    
    fun deleteAudio(filePath: String): Boolean {
        return File(filePath).delete()
    }
    
    fun getMusicDirectory(): File = musicDirectory
}
