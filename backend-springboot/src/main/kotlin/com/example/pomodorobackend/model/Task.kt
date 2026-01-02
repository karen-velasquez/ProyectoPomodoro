package com.example.pomodorobackend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "tasks")
data class Task(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: String,

    @Column(nullable = false)
    val title: String,

    @Column(columnDefinition = "TEXT")
    val description: String? = null,

    @Column(nullable = false)
    val taskType: String, // DAILY, WEEKLY

    @Column(nullable = false)
    val priority: String, // LOW, MEDIUM, HIGH

    @Column(nullable = false)
    val status: String, // PENDING, IN_PROGRESS, COMPLETED

    val dueDate: LocalDateTime? = null,

    val completedAt: LocalDateTime? = null,

    @Column(nullable = false)
    val pomodoroCount: Int = 0,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now()
)
