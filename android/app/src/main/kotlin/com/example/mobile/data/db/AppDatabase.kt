package com.example.mobile.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.mobile.data.dao.MusicDao
import com.example.mobile.data.dao.PlaylistDao
import com.example.mobile.data.dao.PlaylistMusicDao
import com.example.mobile.model.Music
import com.example.mobile.model.Playlist
import com.example.mobile.model.PlaylistMusic

@Database(
    entities = [Music::class, Playlist::class, PlaylistMusic::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun musicDao(): MusicDao
    abstract fun playlistDao(): PlaylistDao
    abstract fun playlistMusicDao(): PlaylistMusicDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
