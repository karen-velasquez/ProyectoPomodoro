package com.example.pomodorobackend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "pomodoro_sessions")
data class PomodoroSession(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: String,

    @Column(nullable = false)
    val sessionType: String, // WORK, SHORT_BREAK, LONG_BREAK

    @Column(nullable = false)
    val duration: Long,

    @Column(nullable = false)
    val startTime: LocalDateTime,

    val endTime: LocalDateTime? = null,

    @Column(nullable = false)
    val completed: Boolean = false,

    @Column(nullable = false)
    val interrupted: Boolean = false,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
)
