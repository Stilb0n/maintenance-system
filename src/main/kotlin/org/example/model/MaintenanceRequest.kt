package org.example.model

import jakarta.persistence.*
import java.time.LocalDateTime

// Дата-класс заявки на обслуживание.
@Entity
@Table(name = "requests")
data class MaintenanceRequest(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
// В БД хранится числовой внешний ключ client_id, но Hibernate маппит его в объект Client
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    val client: Client? = null,

    val createdAt: LocalDateTime = LocalDateTime.now(),

    val desiredDate: LocalDateTime? = null,

    val deadline: LocalDateTime? = null,

    val contactPhone: String? = null,

    val communicationChannel: String? = null,

    val address: String? = null,

    val description: String,

    @Enumerated(EnumType.STRING)
    val status: RequestStatus
)