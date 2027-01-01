package org.example.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size
import java.time.LocalDateTime

data class CreateRequestDto(

    @field:Positive(message = "ID клиента должен быть положительным числом")
    val clientId: Long? = null,

    val desiredDate: LocalDateTime? = null,

    val deadline: LocalDateTime? = null,

    @field:Pattern(
        regexp = "^\\s*$|^(?=.*\\d)\\+?[0-9\\s()\\-]{7,50}$",
        message = "Некорректный формат контактного телефона"
    )
    val contactPhone: String? = null,

    @field:Size(max = 100, message = "Канал связи не должен превышать 100 символов")
    val communicationChannel: String? = null,

    val address: String? = null,

    @field:NotBlank(message = "Описание заявки не должно быть пустым")
    val description: String
)