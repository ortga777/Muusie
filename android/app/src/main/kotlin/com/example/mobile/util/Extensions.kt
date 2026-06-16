package com.example.mobile.util

import android.content.Context
import androidx.viewbinding.ViewBinding
import androidx.fragment.app.Fragment

/**
 * Extensões úteis para o projeto
 */

// Formatar tempo em millisegundos para MM:SS
fun Long.formatTime(): String {
    val seconds = this / 1000
    val minutes = seconds / 60
    val secs = seconds % 60
    return String.format("%d:%02d", minutes, secs)
}

// Obter nome do arquivo sem extensão
fun String.getFileName(): String {
    return this.substringAfterLast("/").substringBeforeLast(".")
}

// Obter extensão do arquivo
fun String.getFileExtension(): String {
    return this.substringAfterLast(".")
}

// Validar URL do YouTube
fun String.isYoutubeUrl(): Boolean {
    return this.contains("youtube.com") || this.contains("youtu.be")
}

// Extrair ID do vídeo do YouTube
fun String.extractYoutubeVideoId(): String? {
    return if (this.contains("youtube.com")) {
        this.substringAfter("v=").substringBefore("&")
    } else if (this.contains("youtu.be")) {
        this.substringAfterLast("/")
    } else {
        null
    }
}

// Converter segundos para formato MM:SS
fun Int.secondsToTimeFormat(): String {
    val minutes = this / 60
    val seconds = this % 60
    return String.format("%d:%02d", minutes, seconds)
}

// Verificar se é um arquivo de áudio válido
fun String.isAudioFile(): Boolean {
    val extension = this.getFileExtension().lowercase()
    return extension in listOf("mp3", "m4a", "aac", "flac", "wav", "ogg")
}

// Obter tamanho legível do arquivo
fun Long.formatFileSize(): String {
    return when {
        this <= 0L -> "0 B"
        this < 1024L -> "$this B"
        this < 1024L * 1024L -> String.format("%.1f KB", this / 1024.0)
        this < 1024L * 1024L * 1024L -> String.format("%.1f MB", this / (1024.0 * 1024.0))
        else -> String.format("%.1f GB", this / (1024.0 * 1024.0 * 1024.0))
    }
}

// Extensão para Fragment acessar Context de forma segura
fun <T : ViewBinding> Fragment.requireViewBinding(factory: (Context) -> T): T {
    return factory(requireContext())
}

// Obter quantidade de um recurso
fun Context.getCountString(count: Int, singularRes: Int, pluralRes: Int): String {
    return if (count == 1) {
        getString(singularRes)
    } else {
        String.format(getString(pluralRes), count)
    }
}
