package com.example.api.security

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.security.Key
import java.util.Date

@Service
class JwtService(
    @Value("${app.jwt.secret}") private val secret: String,
    @Value("${app.jwt.expiration-ms}") private val expirationMs: Long
) {

    private fun signingKey(): Key = Keys.hmacShaKeyFor(secret.toByteArray(Charsets.UTF_8))

    fun generateToken(subject: String): String {
        val now = Date()
        val expiry = Date(now.time + expirationMs)

        return Jwts.builder()
            .setSubject(subject)
            .setIssuedAt(now)
            .setExpiration(expiry)
            .signWith(signingKey(), SignatureAlgorithm.HS256)
            .compact()
    }

    fun extractSubject(token: String): String? {
        return try {
            Jwts.parserBuilder()
                .setSigningKey(signingKey())
                .build()
                .parseClaimsJws(token)
                .body
                .subject
        } catch (_: Exception) {
            null
        }
    }
}

