package org.example.service

import org.example.dto.CreateEquipmentDto
import org.example.dto.EquipmentResponseDto
import org.example.exception.ResourceNotFoundException
import org.example.model.Equipment
import org.example.repository.ClientRepository
import org.example.repository.EquipmentRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class EquipmentService(
    //два репозитория ибо не может оборудование существовать без клиента
    private val equipmentRepository: EquipmentRepository,
    private val clientRepository: ClientRepository
) {

    fun createEquipment(request: CreateEquipmentDto): EquipmentResponseDto {
        val client = clientRepository.findByIdOrNull(request.clientId) // обязан проверять наличие null ещё до запуска программы. если нет то не скомпилируется
            ?: throw ResourceNotFoundException(
               "Клиент с ID ${request.clientId} не найден"
            )

        val equipment = Equipment(
            client = client,
            equipmentType = request.equipmentType,
            manufacturer = request.manufacturer,
            model = request.model,
            serialNumber = request.serialNumber,
            installationAddress = request.installationAddress,
            description = request.description
        )

        return equipmentRepository.save(equipment).toResponseDto()
    }

    fun getAllEquipment(): List<EquipmentResponseDto> {//toResponseDto -- extension function тут ниже
        return equipmentRepository.findAll().map { it.toResponseDto() }
    }

    fun getEquipmentById(id: Long): EquipmentResponseDto {
        val equipment = equipmentRepository.findByIdOrNull(id)
            ?: throw ResourceNotFoundException(
                "Оборудование с ID $id не найдено"
            )

        return equipment.toResponseDto()
    }

    fun deleteEquipment(id: Long) {
        if (!equipmentRepository.existsById(id)) {
            throw ResourceNotFoundException(
                "Оборудование с ID $id не найдено"
            )
        }

        equipmentRepository.deleteById(id)
    }

    private fun Equipment.toResponseDto() =
        EquipmentResponseDto(
            id = id,
            clientId = client.id,
            equipmentType = equipmentType,
            manufacturer = manufacturer,
            model = model,
            serialNumber = serialNumber,
            installationAddress = installationAddress,
            description = description
        )
}