package com.example.api.repository

import com.example.api.entity.PlaylistEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PlaylistRepository : JpaRepository<PlaylistEntity, Long> {
    fun findByNameAndUserId(name: String, userId: Long): PlaylistEntity?
    fun findByUserId(userId: Long): List<PlaylistEntity>
}
