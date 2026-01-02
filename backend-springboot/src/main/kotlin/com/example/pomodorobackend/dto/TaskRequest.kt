package com.example.pomodorobackend.dto

import java.time.LocalDateTime

data class TaskRequest(
    val userId: String,
    val title: String,
    val description: String? = null,
    val taskType: String,
    val priority: String,
    val status: String,
    val dueDate: LocalDateTime? = null
)

data class SmartGoalRequest(
    val userId: String,
    val specific: String,
    val measurable: String,
    val achievable: String,
    val relevant: String,
    val timeBound: LocalDateTime,
    val category: String? = null,
    val status: String = "ACTIVE"
)

data class PomodoroSessionRequest(
    val userId: String,
    val sessionType: String,
    val duration: Long,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime? = null,
    val completed: Boolean = false,
    val interrupted: Boolean = false
)
