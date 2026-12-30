package org.example.controller

import jakarta.validation.Valid
import org.example.dto.CreateRequestDto
import org.example.dto.MaintenanceRequestResponseDto
import org.example.dto.UpdateRequestStatusDto
import org.example.service.MaintenanceRequestService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/requests")
class RequestController(
    private val requestService: MaintenanceRequestService
) {

    @GetMapping
    open fun getAllRequests(): List<MaintenanceRequestResponseDto> {
        return requestService.getAllRequests()
    }
    @GetMapping("/{id}")
    fun getRequestById(@PathVariable id: Long): MaintenanceRequestResponseDto {
        return requestService.getRequestById(id)
    }

    @PatchMapping("/{id}/status")
    fun updateRequestStatus(
        @PathVariable id: Long,
        @Valid @RequestBody updRequest: UpdateRequestStatusDto
    ): MaintenanceRequestResponseDto {
        return requestService.updateRequestStatus(id, updRequest)
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    fun createRequest(
        @Valid @RequestBody request: CreateRequestDto
    ): MaintenanceRequestResponseDto {
        return requestService.createRequest(request)
    }

    @DeleteMapping("/{id}")
    fun deleteRequest(@PathVariable id: Long): ResponseEntity<Void> {
        requestService.deleteRequest(id)
        return ResponseEntity.noContent().build()
    }
}