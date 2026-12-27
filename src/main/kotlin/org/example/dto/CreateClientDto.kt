package org.example.dto

data class CreateClientDto(
    val clientType: String,
    val name: String,
    val phone: String,
    val additionalPhone: String? = null,
    val contactPerson: String? = null,
    val contactPosition: String? = null,
    val notes: String? = null
)