package com.example.pomodorobackend.repository

import com.example.pomodorobackend.model.Task
import com.example.pomodorobackend.model.SmartGoal
import com.example.pomodorobackend.model.PomodoroSession
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TaskRepository : JpaRepository<Task, Long> {
    fun findByUserId(userId: String): List<Task>
    fun findByUserIdAndTaskType(userId: String, taskType: String): List<Task>
    fun findByUserIdAndStatus(userId: String, status: String): List<Task>
}

@Repository
interface SmartGoalRepository : JpaRepository<SmartGoal, Long> {
    fun findByUserId(userId: String): List<SmartGoal>
    fun findByUserIdAndStatus(userId: String, status: String): List<SmartGoal>
}

@Repository
interface PomodoroSessionRepository : JpaRepository<PomodoroSession, Long> {
    fun findByUserId(userId: String): List<PomodoroSession>
    fun findByUserIdAndCompleted(userId: String, completed: Boolean): List<PomodoroSession>
}
