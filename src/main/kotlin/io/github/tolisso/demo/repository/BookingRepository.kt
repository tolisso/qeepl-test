package io.github.tolisso.demo.repository

import org.springframework.data.mongodb.core.MongoTemplate
import org.springframework.stereotype.Repository

@Repository
class BookingRepository(
    private val mongoTemplate: MongoTemplate
) {

    fun getAll(): List<Booking> {
        return mongoTemplate.findAll(Booking::class.java)
    }

    fun create(booking: Booking) {
        mongoTemplate.insert(booking)
    }
}