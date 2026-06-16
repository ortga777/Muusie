package com.example.mobile.repository

import com.example.mobile.data.dao.PlaylistDao
import com.example.mobile.data.dao.PlaylistMusicDao
import com.example.mobile.model.Playlist
import com.example.mobile.model.PlaylistMusic
import kotlinx.coroutines.flow.Flow

class PlaylistRepository(
    private val playlistDao: PlaylistDao,
    private val playlistMusicDao: PlaylistMusicDao
) {
    
    fun getAllPlaylists(): Flow<List<Playlist>> = playlistDao.getAllPlaylists()
    
    suspend fun insertPlaylist(playlist: Playlist): Long = playlistDao.insertPlaylist(playlist)
    
    suspend fun updatePlaylist(playlist: Playlist) = playlistDao.updatePlaylist(playlist)
    
    suspend fun deletePlaylist(playlist: Playlist) = playlistDao.deletePlaylist(playlist)
    
    suspend fun deletePlaylistById(id: Long) = playlistDao.deletePlaylistById(id)
    
    suspend fun getPlaylistById(id: Long): Playlist? = playlistDao.getPlaylistById(id)
    
    suspend fun addMusicToPlaylist(playlistId: Long, musicId: Long) {
        playlistMusicDao.addMusicToPlaylist(
            PlaylistMusic(playlistId = playlistId, musicId = musicId)
        )
    }
    
    suspend fun removeMusicFromPlaylist(playlistId: Long, musicId: Long) {
        playlistMusicDao.removeMusicFromPlaylistById(playlistId, musicId)
    }
    
    fun getMusicIdsInPlaylist(playlistId: Long): Flow<List<Long>> {
        return playlistMusicDao.getMusicIdsInPlaylist(playlistId)
    }
    
    suspend fun clearPlaylist(playlistId: Long) {
        playlistMusicDao.clearPlaylist(playlistId)
    }
}
