package org.example.model

import jakarta.persistence.*

// дата класс запросов обслуживания.
@Entity
data class MaintenanceRequest(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val equipmentName: String,

    val description: String,

    @Enumerated(EnumType.STRING)
    val status: RequestStatus
)