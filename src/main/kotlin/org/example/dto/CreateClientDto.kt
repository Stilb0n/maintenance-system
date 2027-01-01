package org.example.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class CreateClientDto(
    @field:NotBlank(message = "Тип клиента не должен быть пустым")
    @field:Size(max = 50, message = "Тип клиента не должен превышать 50 символов")
    val clientType: String,

    @field:NotBlank(message = "Имя или название клиента не должно быть пустым")
    @field:Size(max = 255, message = "Имя или название клиента не должно превышать 255 символов")
    val name: String,

    @field:NotBlank(message = "Телефон не должен быть пустым")
    @field:Pattern(
        regexp = "^\\+?[0-9\\s\\-()]{7,20}$",
        message = "Некорректный формат основного телефона"
    )
    val phone: String,

    @field:Pattern(
        regexp = "^\\+?[0-9\\s\\-()]{7,20}$",
        message = "Некорректный формат дополнительного телефона"
    )
    val additionalPhone: String? = null,

    @field:Size(max = 255, message = "ФИО контактного лица не должно превышать 255 символов")
    val contactPerson: String? = null,

    @field:Size(max = 255, message = "Должность не должна превышать 100 символов")
    val contactPosition: String? = null,

    val notes: String? = null
)
