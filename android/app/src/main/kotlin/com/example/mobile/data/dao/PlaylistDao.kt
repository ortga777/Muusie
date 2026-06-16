package com.example.mobile.data.dao

import androidx.room.*
import com.example.mobile.model.Playlist
import com.example.mobile.model.PlaylistMusic
import com.example.mobile.model.PlaylistWithMusic
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaylistDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlaylist(playlist: Playlist): Long
    
    @Update
    suspend fun updatePlaylist(playlist: Playlist)
    
    @Delete
    suspend fun deletePlaylist(playlist: Playlist)
    
    @Query("SELECT * FROM playlist ORDER BY lastModified DESC")
    fun getAllPlaylists(): Flow<List<Playlist>>
    
    @Query("SELECT * FROM playlist WHERE id = :id")
    suspend fun getPlaylistById(id: Long): Playlist?
    
    @Query("DELETE FROM playlist WHERE id = :id")
    suspend fun deletePlaylistById(id: Long)
}

@Dao
interface PlaylistMusicDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addMusicToPlaylist(playlistMusic: PlaylistMusic)
    
    @Delete
    suspend fun removeMusicFromPlaylist(playlistMusic: PlaylistMusic)
    
    @Query("SELECT musicId FROM playlist_music WHERE playlistId = :playlistId ORDER BY position")
    fun getMusicIdsInPlaylist(playlistId: Long): Flow<List<Long>>
    
    @Query("DELETE FROM playlist_music WHERE playlistId = :playlistId AND musicId = :musicId")
    suspend fun removeMusicFromPlaylistById(playlistId: Long, musicId: Long)
    
    @Query("DELETE FROM playlist_music WHERE playlistId = :playlistId")
    suspend fun clearPlaylist(playlistId: Long)
}
