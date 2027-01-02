package org.example.controller

import jakarta.validation.Valid
import org.example.dto.CreateEquipmentDto
import org.example.dto.EquipmentResponseDto
import org.example.service.EquipmentService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/equipment")
class EquipmentController(
    private val equipmentService: EquipmentService
) {

    @PostMapping
    fun createEquipment(
        @Valid @RequestBody request: CreateEquipmentDto
    ): ResponseEntity<EquipmentResponseDto> {
        val equipment = equipmentService.createEquipment(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(equipment)
    }

    @GetMapping
    fun getAllEquipment(): ResponseEntity<List<EquipmentResponseDto>> {
        return ResponseEntity.ok(equipmentService.getAllEquipment())
    }

    @GetMapping("/{id}")
    fun getEquipmentById(
        @PathVariable id: Long
    ): ResponseEntity<EquipmentResponseDto> {
        return ResponseEntity.ok(equipmentService.getEquipmentById(id))
    }

    @DeleteMapping("/{id}")
    fun deleteEquipment(
        @PathVariable id: Long
    ): ResponseEntity<Void> {
        equipmentService.deleteEquipment(id)
        return ResponseEntity.noContent().build()
    }
}