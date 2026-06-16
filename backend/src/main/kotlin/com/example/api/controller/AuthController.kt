package com.example.api.controller

import com.example.api.model.LoginDTO
import com.example.api.model.RegisterDTO
import com.example.api.repository.UserRepository
import com.example.api.security.JwtService
import lombok.AllArgsConstructor
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
@CrossOrigin(origins = ["*"])
class AuthController(
    private val userRepository: UserRepository,
    private val jwtService: JwtService
) {

    private val passwordEncoder = BCryptPasswordEncoder()

    @PostMapping("/register")
    fun register(@RequestBody register: RegisterDTO): ResponseEntity<Any> {
        if (userRepository.existsByEmail(register.email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(mapOf("message" to "Email already in use"))
        }
        if (userRepository.existsByUsername(register.username)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(mapOf("message" to "Username already in use"))
        }

        val user = com.example.api.entity.UserEntity(
            username = register.username,
            email = register.email,
            password = passwordEncoder.encode(register.password)
        )

        userRepository.save(user)

        return ResponseEntity.status(HttpStatus.CREATED).body(mapOf("message" to "User registered"))
    }

    @PostMapping("/login")
    fun login(@RequestBody login: LoginDTO): ResponseEntity<Map<String, String>> {
        val user = userRepository.findByEmail(login.email)
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("message" to "Invalid credentials"))

        val ok = passwordEncoder.matches(login.password, user.password)
        if (!ok) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("message" to "Invalid credentials"))
        }

        val token = jwtService.generateToken(user.email)
        return ResponseEntity.ok(mapOf("token" to token))
    }
}

