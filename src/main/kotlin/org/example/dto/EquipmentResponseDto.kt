package org.example.dto

data class EquipmentResponseDto(
    val id: Long,
    val clientId: Long,
    val equipmentType: String,
    val manufacturer: String,
    val model: String,
    val serialNumber: String?,
    val installationAddress: String?,
    val description: String?
)