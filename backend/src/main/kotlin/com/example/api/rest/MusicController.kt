package com.example.api.rest

import com.example.api.model.MusicDTO
import com.example.api.model.CreateMusicDTO
import com.example.api.model.UpdateMusicDTO
import com.example.api.service.MusicService
import lombok.AllArgsConstructor
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/musics")
@AllArgsConstructor
@CrossOrigin(origins = ["*"])
class MusicController(

    private val musicService: MusicService
) {
    
    @GetMapping
    fun getAllMusics(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<MusicDTO>> {
        val pageable = PageRequest.of(page, size)
        val musics = musicService.getAllMusics(pageable)
        return ResponseEntity.ok(musics)
    }
    
    @GetMapping("/{id}")
    fun getMusicById(@PathVariable id: Long): ResponseEntity<MusicDTO> {
        val music = musicService.getMusicById(id)
        return ResponseEntity.ok(music)
    }
    
    @GetMapping("/search")
    fun searchMusics(
        @RequestParam query: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<MusicDTO>> {
        val pageable = PageRequest.of(page, size)
        val musics = musicService.searchMusics(query, pageable)
        return ResponseEntity.ok(musics)
    }
    
    @PostMapping("/download")
    fun downloadFromYoutube(@RequestBody createDTO: CreateMusicDTO): ResponseEntity<MusicDTO> {
        val music = musicService.downloadMusicFromYoutube(
            createDTO.youtubeVideoId,
            createDTO
        )
        return ResponseEntity.status(HttpStatus.CREATED).body(music)
    }
    
    @DeleteMapping("/{id}")
    fun deleteMusic(@PathVariable id: Long): ResponseEntity<Void> {
        musicService.deleteMusic(id)
        return ResponseEntity.noContent().build()
    }
    
    @GetMapping("/status/{status}")
    fun getMusicsByStatus(
        @PathVariable status: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Page<MusicDTO>> {
        val pageable = PageRequest.of(page, size)
        val musics = musicService.getDownloadedMusicsByStatus(status, pageable)
        return ResponseEntity.ok(musics)
    }
}
