package com.example.mobile.service

import retrofit2.http.*
import com.example.mobile.model.Music
import com.example.mobile.model.Playlist

interface BackendApi {
    
    // Music Endpoints
    @GET("api/v1/musics")
    suspend fun getAllMusics(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 10
    ): ApiResponse<List<Music>>
    
    @GET("api/v1/musics/{id}")
    suspend fun getMusicById(@Path("id") id: Long): ApiResponse<Music>
    
    @GET("api/v1/musics/search")
    suspend fun searchMusics(
        @Query("query") query: String,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 10
    ): ApiResponse<List<Music>>
    
    @POST("api/v1/musics/download")
    suspend fun downloadMusicFromYoutube(@Body request: DownloadRequest): ApiResponse<Music>
    
    @DELETE("api/v1/musics/{id}")
    suspend fun deleteMusic(@Path("id") id: Long): ApiResponse<Void>
    
    // Playlist Endpoints
    @GET("api/v1/playlists")
    suspend fun getAllPlaylists(): ApiResponse<List<Playlist>>
    
    @GET("api/v1/playlists/{id}")
    suspend fun getPlaylistById(@Path("id") id: Long): ApiResponse<PlaylistDetail>
    
    @POST("api/v1/playlists")
    suspend fun createPlaylist(@Body request: CreatePlaylistRequest): ApiResponse<Playlist>
    
    @PUT("api/v1/playlists/{id}")
    suspend fun updatePlaylist(
        @Path("id") id: Long,
        @Body request: CreatePlaylistRequest
    ): ApiResponse<Playlist>
    
    @DELETE("api/v1/playlists/{id}")
    suspend fun deletePlaylist(@Path("id") id: Long): ApiResponse<Void>
    
    @POST("api/v1/playlists/{playlistId}/musics/{musicId}")
    suspend fun addMusicToPlaylist(
        @Path("playlistId") playlistId: Long,
        @Path("musicId") musicId: Long
    ): ApiResponse<PlaylistDetail>
    
    @DELETE("api/v1/playlists/{playlistId}/musics/{musicId}")
    suspend fun removeMusicFromPlaylist(
        @Path("playlistId") playlistId: Long,
        @Path("musicId") musicId: Long
    ): ApiResponse<PlaylistDetail>
    
    // Health Check
    @GET("api/v1/health")
    suspend fun health(): ApiResponse<HealthResponse>
}

data class ApiResponse<T>(
    val status: String,
    val data: T?,
    val message: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

data class HealthResponse(
    val status: String,
    val message: String,
    val version: String
)

data class DownloadRequest(
    val title: String,
    val artist: String,
    val duration: Long,
    val youtubeVideoId: String,
    val thumbnailUrl: String? = null
)

data class CreatePlaylistRequest(
    val name: String,
    val description: String? = null
)

data class PlaylistDetail(
    val id: Long,
    val name: String,
    val description: String?,
    val musics: List<Music>,
    val createdAt: String,
    val updatedAt: String
)

