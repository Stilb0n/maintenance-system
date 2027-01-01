package org.example.service

import org.example.dto.CreateRequestDto
import org.example.dto.MaintenanceRequestResponseDto
import org.example.dto.UpdateRequestStatusDto
import org.example.exception.InvalidStatusTransitionException
import org.example.exception.ResourceNotFoundException
import org.example.model.MaintenanceRequest
import org.example.model.RequestStatus
import org.example.repository.ClientRepository
import org.example.repository.MaintenanceRequestRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class MaintenanceRequestService(
    private val requestRepository: MaintenanceRequestRepository,
    private val clientRepository: ClientRepository
) {
    private val allowedTransitions = mapOf(
        RequestStatus.NEW to setOf(
            RequestStatus.ASSIGNED,
            RequestStatus.CLOSED,
            RequestStatus.CANCELLED
        ),
        RequestStatus.ASSIGNED to setOf(
            RequestStatus.IN_PROGRESS,
            RequestStatus.COMPLETED,
            RequestStatus.NEW,
            RequestStatus.CLOSED,
            RequestStatus.CANCELLED
        ),
        RequestStatus.IN_PROGRESS to setOf(
            RequestStatus.COMPLETED,
            RequestStatus.ASSIGNED,
            RequestStatus.CLOSED,
            RequestStatus.CANCELLED
        ),
        RequestStatus.COMPLETED to setOf(
            RequestStatus.CLOSED,
            RequestStatus.REWORK,
            RequestStatus.CANCELLED
        ),
        RequestStatus.REWORK to setOf(
            RequestStatus.COMPLETED,
            RequestStatus.CANCELLED
        ),
        RequestStatus.CANCELLED to setOf(
            RequestStatus.NEW
        ),
        RequestStatus.CLOSED to emptySet()
    )
    fun getAllRequests(): List<MaintenanceRequestResponseDto> {
        return requestRepository.findAll().map { it.toResponseDto() }
    }

    fun getRequestById(id: Long): MaintenanceRequestResponseDto {
        val request = requestRepository.findByIdOrNull(id)
            ?: throw ResourceNotFoundException("Заявка с ID $id не найдена")
        return request.toResponseDto()
    }

    fun createRequest(request: CreateRequestDto): MaintenanceRequestResponseDto {
        val client = request.clientId?.let { clientId ->
            clientRepository.findByIdOrNull(clientId)
                ?: throw ResourceNotFoundException("Клиент с ID $clientId не найден")
        }
        val newRequest = MaintenanceRequest(
            client = client,
            desiredDate = request.desiredDate,
            deadline = request.deadline,
            contactPhone = request.contactPhone,
            communicationChannel = request.communicationChannel,
            address = request.address,
            description = request.description,
            status = RequestStatus.NEW
        )

        return requestRepository.save(newRequest).toResponseDto()
    }

    fun updateRequestStatus(
        id: Long,
        request: UpdateRequestStatusDto
    ): MaintenanceRequestResponseDto {
        val existingRequest = requestRepository.findByIdOrNull(id)
            ?: throw ResourceNotFoundException("Заявка с ID $id не найдена")

        val currentStatus = existingRequest.status
        val newStatus = request.status

        if (newStatus !in allowedTransitions[currentStatus].orEmpty()) {
            throw InvalidStatusTransitionException(
                "Нельзя изменить статус заявки с $currentStatus на $newStatus"
            )
        }

        val updatedRequest = existingRequest.copy(status = newStatus)
        return requestRepository.save(updatedRequest).toResponseDto()
    }

    fun deleteRequest(id: Long) {
        if (!requestRepository.existsById(id)) {
            throw ResourceNotFoundException("Заявка с ID $id не найдена")
        }

        requestRepository.deleteById(id)
    }
    private fun MaintenanceRequest.toResponseDto() =
        MaintenanceRequestResponseDto(
            id = id,
            clientId = client?.id,
            createdAt = createdAt,
            desiredDate = desiredDate,
            deadline = deadline,
            contactPhone = contactPhone,
            communicationChannel = communicationChannel,
            address = address,
            description = description,
            status = status
        )
}