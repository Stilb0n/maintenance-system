package org.example.model

import jakarta.validation.constraints.NotBlank
import java.time.LocalDateTime

data class CreateRequestDto(

    val clientId: Long? = null,

    val desiredDate: LocalDateTime? = null,

    val deadline: LocalDateTime? = null,

    val contactPhone: String? = null,

    val communicationChannel: String? = null,

    val address: String? = null,

    @field:NotBlank(message = "Описание заявки не должно быть пустым")
    val description: String
)