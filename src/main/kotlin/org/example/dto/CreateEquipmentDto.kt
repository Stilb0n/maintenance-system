package org.example.dto

data class CreateEquipmentDto(
    val clientId: Long,
    val equipmentType: String,
    val manufacturer: String,
    val model: String,
    val serialNumber: String? = null,
    val installationAddress: String? = null,
    val description: String? = null
)