package org.example.dto

data class ClientResponseDto(
    val id: Long,
    val clientType: String,
    val name: String,
    val phone: String,
    val additionalPhone: String?,
    val contactPerson: String?,
    val contactPosition: String?,
    val notes: String?
)