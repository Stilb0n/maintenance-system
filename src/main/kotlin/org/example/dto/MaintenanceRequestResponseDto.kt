package org.example.dto

import org.example.model.RequestStatus
import java.time.LocalDateTime

data class MaintenanceRequestResponseDto(
    val id: Long,
    val clientId: Long?,
    val createdAt: LocalDateTime,
    val desiredDate: LocalDateTime?,
    val deadline: LocalDateTime?,
    val contactPhone: String?,
    val communicationChannel: String?,
    val address: String?,
    val description: String,
    val status: RequestStatus
)