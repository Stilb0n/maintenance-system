package org.example.service

import org.example.exception.InvalidStatusTransitionException
import org.example.exception.RequestNotFoundException
import org.example.model.CreateRequestDto
import org.example.model.MaintenanceRequest
import org.example.model.RequestStatus
import org.example.model.UpdateRequestStatusDto
import org.example.repository.MaintenanceRequestRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class MaintenanceRequestService(
    private val requestRepository: MaintenanceRequestRepository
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
    fun getAllRequests(): List<MaintenanceRequest> {
        return requestRepository.findAll()
    }

    fun getRequestById(id: Long): MaintenanceRequest {
        return requestRepository.findByIdOrNull(id)
            ?: throw RequestNotFoundException("Заявка с ID $id не найдена")
    }

    fun createRequest(request: CreateRequestDto): MaintenanceRequest {
        val newRequest = MaintenanceRequest(
            clientId = request.clientId,
            desiredDate = request.desiredDate,
            deadline = request.deadline,
            contactPhone = request.contactPhone,
            communicationChannel = request.communicationChannel,
            address = request.address,
            description = request.description,
            status = RequestStatus.NEW
        )

        return requestRepository.save(newRequest)
    }

    fun updateRequestStatus(
        id: Long,
        request: UpdateRequestStatusDto
    ): MaintenanceRequest {
        val existingRequest = getRequestById(id)
        val currentStatus = existingRequest.status
        val newStatus = request.status

        if (newStatus !in allowedTransitions[currentStatus].orEmpty()) {
            throw InvalidStatusTransitionException(
                "Нельзя изменить статус заявки с $currentStatus на $newStatus"
            )
        }
        val updatedRequest = existingRequest.copy(status = newStatus)
        return requestRepository.save(updatedRequest)
    }

    fun deleteRequest(id: Long) {
        if (!requestRepository.existsById(id)) {
            throw RequestNotFoundException("Заявка с ID $id не найдена")
        }

        requestRepository.deleteById(id)
    }
}