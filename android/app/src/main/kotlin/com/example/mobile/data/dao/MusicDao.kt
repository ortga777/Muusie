package com.example.mobile.data.dao

import androidx.room.*
import com.example.mobile.model.Music
import kotlinx.coroutines.flow.Flow

@Dao
interface MusicDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMusic(music: Music): Long
    
    @Update
    suspend fun updateMusic(music: Music)
    
    @Delete
    suspend fun deleteMusic(music: Music)
    
    @Query("SELECT * FROM music ORDER BY dateAdded DESC")
    fun getAllMusic(): Flow<List<Music>>
    
    @Query("SELECT * FROM music WHERE isFavorite = 1 ORDER BY dateAdded DESC")
    fun getFavoriteMusic(): Flow<List<Music>>
    
    @Query("SELECT * FROM music WHERE title LIKE '%' || :query || '%' OR artist LIKE '%' || :query || '%'")
    fun searchMusic(query: String): Flow<List<Music>>
    
    @Query("SELECT * FROM music WHERE id = :id")
    suspend fun getMusicById(id: Long): Music?
    
    @Query("UPDATE music SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: Long, isFavorite: Boolean)
    
    @Query("DELETE FROM music WHERE id = :id")
    suspend fun deleteMusicById(id: Long)
    
    @Query("SELECT COUNT(*) FROM music")
    fun getMusicCount(): Flow<Int>
}
