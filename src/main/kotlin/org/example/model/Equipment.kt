package org.example.model

import jakarta.persistence.*

@Entity
@Table(name = "equipment")
data class Equipment(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    val client: Client,

    val equipmentType: String,
    val manufacturer: String,
    val model: String,

    val serialNumber: String? = null,
    val installationAddress: String? = null,
    val description: String? = null
)