package org.example.controller

import org.example.dto.ClientResponseDto
import org.example.dto.CreateClientDto
import org.example.service.ClientService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/clients")
class ClientController(
    private val clientService: ClientService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createClient(
        @RequestBody request: CreateClientDto
    ): ClientResponseDto {
        return clientService.createClient(request)
    }

    @GetMapping
    fun getAllClients(): List<ClientResponseDto> {
        return clientService.getAllClients()
    }

    @GetMapping("/{id}")
    fun getClientById(
        @PathVariable id: Long
    ): ClientResponseDto {
        return clientService.getClientById(id)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteClient(@PathVariable id: Long) {
        clientService.deleteClient(id)
    }
}