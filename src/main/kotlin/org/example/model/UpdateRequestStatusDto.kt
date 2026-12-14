package org.example.model
import jakarta.validation.constraints.NotNull

import jakarta.validation.constraints.NotBlank

data class UpdateRequestStatusDto(
    @field:NotNull(message = "Статус заявки не должен быть пустым")
    val status: RequestStatus
)