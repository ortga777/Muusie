package com.example.mobile.util

import android.content.Context
import com.example.mobile.data.db.AppDatabase
import com.example.mobile.repository.MusicRepository
import com.example.mobile.repository.PlaylistRepository
import com.example.mobile.service.AudioPlayerService
import com.example.mobile.service.DownloadService

/**
 * Localizador de serviços (Service Locator)
 * Em produção, use Dagger Hilt para injeção de dependência
 */
object ServiceLocator {
    
    private var database: AppDatabase? = null
    private var musicRepository: MusicRepository? = null
    private var playlistRepository: PlaylistRepository? = null
    private var audioPlayerService: AudioPlayerService? = null
    private var downloadService: DownloadService? = null
    
    fun initializeDatabase(context: Context) {
        if (database == null) {
            database = AppDatabase.getDatabase(context)
        }
    }
    
    fun getDatabase(context: Context): AppDatabase {
        if (database == null) {
            initializeDatabase(context)
        }
        return database!!
    }
    
    fun getMusicRepository(context: Context): MusicRepository {
        if (musicRepository == null) {
            val db = getDatabase(context)
            musicRepository = MusicRepository(db.musicDao())
        }
        return musicRepository!!
    }
    
    fun getPlaylistRepository(context: Context): PlaylistRepository {
        if (playlistRepository == null) {
            val db = getDatabase(context)
            playlistRepository = PlaylistRepository(db.playlistDao(), db.playlistMusicDao())
        }
        return playlistRepository!!
    }
    
    fun getAudioPlayerService(context: Context): AudioPlayerService {
        if (audioPlayerService == null) {
            audioPlayerService = AudioPlayerService(context)
        }
        return audioPlayerService!!
    }
    
    fun getDownloadService(context: Context): DownloadService {
        if (downloadService == null) {
            downloadService = DownloadService(context)
        }
        return downloadService!!
    }
    
    fun reset() {
        database = null
        musicRepository = null
        playlistRepository = null
        audioPlayerService = null
        downloadService = null
    }
}
