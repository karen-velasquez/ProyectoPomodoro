package com.example.pomodorobackend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "smart_goals")
data class SmartGoal(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: String,

    @Column(nullable = false)
    val specific: String,

    @Column(nullable = false)
    val measurable: String,

    @Column(nullable = false)
    val achievable: String,

    @Column(nullable = false)
    val relevant: String,

    @Column(nullable = false)
    val timeBound: LocalDateTime,

    @Column(nullable = false)
    val progress: Int = 0,

    @Column(nullable = false)
    val status: String, // ACTIVE, COMPLETED, ABANDONED

    val category: String? = null,

    @Column(nullable = false)
    val startDate: LocalDateTime = LocalDateTime.now(),

    val completedAt: LocalDateTime? = null,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now()
)
