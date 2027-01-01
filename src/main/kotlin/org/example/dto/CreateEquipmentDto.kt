package org.example.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size

data class CreateEquipmentDto(
    @field:Positive(message = "ID клиента должен быть положительным числом")
    val clientId: Long,

    @field:NotBlank(message = "Тип оборудования не должен быть пустым")
    @field:Size(max = 100, message = "Тип оборудования не должен превышать 100 символов")
    val equipmentType: String,

    @field:NotBlank(message = "Производитель не должен быть пустым")
    @field:Size(max = 255, message = "Название производителя не должно превышать 255 символов")
    val manufacturer: String,

    @field:NotBlank(message = "Модель не должна быть пустой")
    @field:Size(max = 255, message = "Название модели не должно превышать 255 символов")
    val model: String,

    @field:Size(max = 255, message = "Серийный номер не должен превышать 255 символов")
    val serialNumber: String? = null,

    val installationAddress: String? = null,
    val description: String? = null
)
