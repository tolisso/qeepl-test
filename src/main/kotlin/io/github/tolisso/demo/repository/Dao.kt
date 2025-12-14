package io.github.tolisso.demo.repository

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "booking")
data class Booking(
    @Id
    val id: String? = null,
    val name: String,
)