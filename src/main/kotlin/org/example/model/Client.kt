package org.example.model

import jakarta.persistence.*

@Entity
@Table(name = "clients")
data class Client(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val clientType: String,

    val name: String,

    val phone: String,

    val additionalPhone: String? = null,

    val contactPerson: String? = null,

    val contactPosition: String? = null,

    val notes: String? = null
)