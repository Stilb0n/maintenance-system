package org.example.dto

import jakarta.validation.constraints.NotNull
import org.example.model.RequestStatus

data class UpdateRequestStatusDto(
    @field:NotNull(message = "Статус заявки не должен быть пустым")
    val status: RequestStatus
)