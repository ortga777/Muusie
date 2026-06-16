package com.example.mobile.repository

import com.example.mobile.data.dao.MusicDao
import com.example.mobile.model.Music
import kotlinx.coroutines.flow.Flow

class MusicRepository(private val musicDao: MusicDao) {
    
    fun getAllMusic(): Flow<List<Music>> = musicDao.getAllMusic()
    
    fun getFavoriteMusic(): Flow<List<Music>> = musicDao.getFavoriteMusic()
    
    fun searchMusic(query: String): Flow<List<Music>> = musicDao.searchMusic(query)
    
    fun getMusicCount(): Flow<Int> = musicDao.getMusicCount()
    
    suspend fun insertMusic(music: Music): Long = musicDao.insertMusic(music)
    
    suspend fun updateMusic(music: Music) = musicDao.updateMusic(music)
    
    suspend fun deleteMusic(music: Music) = musicDao.deleteMusic(music)
    
    suspend fun deleteMusicById(id: Long) = musicDao.deleteMusicById(id)
    
    suspend fun getMusicById(id: Long): Music? = musicDao.getMusicById(id)
    
    suspend fun toggleFavorite(id: Long, isFavorite: Boolean) = 
        musicDao.toggleFavorite(id, isFavorite)
}
