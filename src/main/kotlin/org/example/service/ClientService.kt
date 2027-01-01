package org.example.service

import org.example.dto.ClientResponseDto
import org.example.dto.CreateClientDto
import org.example.exception.ResourceNotFoundException
import org.example.model.Client
import org.example.repository.ClientRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class ClientService(
    private val clientRepository: ClientRepository
) {

    fun createClient(request: CreateClientDto): ClientResponseDto {
        val client = Client(
            clientType = request.clientType,
            name = request.name,
            phone = request.phone,
            additionalPhone = request.additionalPhone,
            contactPerson = request.contactPerson,
            contactPosition = request.contactPosition,
            notes = request.notes
        )

        val savedClient = clientRepository.save(client)

        return ClientResponseDto(
            id = savedClient.id,
            clientType = savedClient.clientType,
            name = savedClient.name,
            phone = savedClient.phone,
            additionalPhone = savedClient.additionalPhone,
            contactPerson = savedClient.contactPerson,
            contactPosition = savedClient.contactPosition,
            notes = savedClient.notes
        )
    }
    fun getAllClients(): List<ClientResponseDto> {
        return clientRepository.findAll().map { client ->
            ClientResponseDto(
                id = client.id,
                clientType = client.clientType,
                name = client.name,
                phone = client.phone,
                additionalPhone = client.additionalPhone,
                contactPerson = client.contactPerson,
                contactPosition = client.contactPosition,
                notes = client.notes
            )
        }
    }
    fun getClientById(id: Long): ClientResponseDto {
        val client = clientRepository.findByIdOrNull(id)
            ?: throw ResourceNotFoundException("Клиент с ID $id не найден")

        return ClientResponseDto(
            id = client.id,
            clientType = client.clientType,
            name = client.name,
            phone = client.phone,
            additionalPhone = client.additionalPhone,
            contactPerson = client.contactPerson,
            contactPosition = client.contactPosition,
            notes = client.notes
        )
    }
    fun deleteClient(id: Long) {
        if (!clientRepository.existsById(id)) {
            throw ResourceNotFoundException("Клиент с ID $id не найден")
        }

        clientRepository.deleteById(id)
    }
}