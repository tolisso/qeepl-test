package io.github.tolisso.demo.security

import org.springframework.boot.context.properties.ConfigurationProperties
import io.jsonwebtoken.*
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Component
import java.util.*
import javax.crypto.SecretKey
import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.concurrent.atomics.incrementAndFetch

object JwtProperties {
    val secret: String = "my-secret-secret-secret-secret-secret"
    val expirationMs: Long = 86400000
}

data class UserInfo(
    val id: String,
    val isAdmin: Boolean
)

@Component
class JwtTokenUtil() {
    private val secretKey: SecretKey = Keys.hmacShaKeyFor(JwtProperties.secret.toByteArray())

    fun generateUserToken(userId: Long, isAdmin: Boolean): String = Jwts.builder()
        .subject(userId.toString())
        .claim("jwtType", "user")
        .claim("isAdmin", isAdmin)
        .expiration(Date(System.currentTimeMillis() + JwtProperties.expirationMs))
        .signWith(secretKey)
        .compact()

    fun validateToken(token: String): UserInfo? {
        val parsedJwt = try {
            Jwts.parser()
                .verifyWith(secretKey)
                .require("jwtType", "user")
                .build()
                .parseSignedClaims(token)
                .payload
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }

        val expiration = parsedJwt.expiration ?: return null
        val subject = parsedJwt.subject ?: return null
        val isAdmin = parsedJwt["isAdmin"]?.toString()?.toBooleanStrictOrNull() ?: return null

        if (expiration.before(Date())) return null // expired

        return UserInfo(subject, isAdmin)
    }
}