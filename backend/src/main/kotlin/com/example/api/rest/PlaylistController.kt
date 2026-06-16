package com.example.api.rest

import com.example.api.model.PlaylistDTO
import com.example.api.model.CreatePlaylistDTO
import com.example.api.model.PlaylistDetailDTO
import com.example.api.service.PlaylistService
import lombok.AllArgsConstructor
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/playlists")
@AllArgsConstructor
@CrossOrigin(origins = ["*"])
class PlaylistController(
    private val playlistService: PlaylistService
) {
    
    @GetMapping
    fun getAllPlaylists(): ResponseEntity<List<PlaylistDTO>> {
        val playlists = playlistService.getAllPlaylists()
        return ResponseEntity.ok(playlists)
    }
    
    @GetMapping("/{id}")
    fun getPlaylistById(@PathVariable id: Long): ResponseEntity<PlaylistDetailDTO> {
        val playlist = playlistService.getPlaylistById(id)
        return ResponseEntity.ok(playlist)
    }
    
    @PostMapping
    fun createPlaylist(@RequestBody createDTO: CreatePlaylistDTO): ResponseEntity<PlaylistDTO> {
        val playlist = playlistService.createPlaylist(createDTO)
        return ResponseEntity.status(HttpStatus.CREATED).body(playlist)
    }
    
    @PutMapping("/{id}")
    fun updatePlaylist(
        @PathVariable id: Long,
        @RequestBody createDTO: CreatePlaylistDTO
    ): ResponseEntity<PlaylistDTO> {
        val playlist = playlistService.updatePlaylist(id, createDTO)
        return ResponseEntity.ok(playlist)
    }
    
    @DeleteMapping("/{id}")
    fun deletePlaylist(@PathVariable id: Long): ResponseEntity<Void> {
        playlistService.deletePlaylist(id)
        return ResponseEntity.noContent().build()
    }
    
    @PostMapping("/{playlistId}/musics/{musicId}")
    fun addMusicToPlaylist(
        @PathVariable playlistId: Long,
        @PathVariable musicId: Long
    ): ResponseEntity<PlaylistDetailDTO> {
        val playlist = playlistService.addMusicToPlaylist(playlistId, musicId)
        return ResponseEntity.ok(playlist)
    }
    
    @DeleteMapping("/{playlistId}/musics/{musicId}")
    fun removeMusicFromPlaylist(
        @PathVariable playlistId: Long,
        @PathVariable musicId: Long
    ): ResponseEntity<PlaylistDetailDTO> {
        val playlist = playlistService.removeMusicFromPlaylist(playlistId, musicId)
        return ResponseEntity.ok(playlist)
    }
}
