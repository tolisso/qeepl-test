package io.github.tolisso.demo.controller

import io.github.tolisso.demo.repository.Booking
import io.github.tolisso.demo.repository.BookingRepository
import io.github.tolisso.demo.security.JwtTokenUtil
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class AuthenticationRequest(val userId: Long, val isAdmin: Boolean)
data class AuthenticationResponse(val token: String)

@RestController
@RequestMapping("/api")
class AuthenticationController(
    private val jwtTokenUtil: JwtTokenUtil,
    private val bookingRepository: BookingRepository,
) {

    @PostMapping("/auth/login")
    fun authenticate(@RequestBody request: AuthenticationRequest): ResponseEntity<AuthenticationResponse> {

        val accessToken = jwtTokenUtil.generateUserToken(request.userId, request.isAdmin)

        return ResponseEntity.ok(
            AuthenticationResponse(
                token = accessToken,
            )
        )
    }

    @PostMapping("/main")
    fun create() {
        bookingRepository.create(Booking("1", "c"))
        println(bookingRepository.getAll())
    }
}