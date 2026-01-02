package com.example.pomodorobackend.service

import com.example.pomodorobackend.dto.SmartGoalRequest
import com.example.pomodorobackend.model.SmartGoal
import com.example.pomodorobackend.repository.SmartGoalRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class SmartGoalService(private val smartGoalRepository: SmartGoalRepository) {

    fun getGoalsByUserId(userId: String): List<SmartGoal> {
        return smartGoalRepository.findByUserId(userId)
    }

    fun getGoalsByStatus(userId: String, status: String): List<SmartGoal> {
        return smartGoalRepository.findByUserIdAndStatus(userId, status)
    }

    fun getGoalById(id: Long): SmartGoal? {
        return smartGoalRepository.findById(id).orElse(null)
    }

    fun createGoal(request: SmartGoalRequest): SmartGoal {
        val goal = SmartGoal(
            userId = request.userId,
            specific = request.specific,
            measurable = request.measurable,
            achievable = request.achievable,
            relevant = request.relevant,
            timeBound = request.timeBound,
            category = request.category,
            status = request.status,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
        return smartGoalRepository.save(goal)
    }

    fun updateGoal(id: Long, request: SmartGoalRequest): SmartGoal? {
        val existingGoal = smartGoalRepository.findById(id).orElse(null) ?: return null

        val updatedGoal = existingGoal.copy(
            specific = request.specific,
            measurable = request.measurable,
            achievable = request.achievable,
            relevant = request.relevant,
            timeBound = request.timeBound,
            category = request.category,
            status = request.status,
            updatedAt = LocalDateTime.now()
        )

        return smartGoalRepository.save(updatedGoal)
    }

    fun deleteGoal(id: Long) {
        smartGoalRepository.deleteById(id)
    }

    fun updateProgress(id: Long, progress: Int): SmartGoal? {
        val goal = smartGoalRepository.findById(id).orElse(null) ?: return null

        val updatedGoal = goal.copy(
            progress = progress.coerceIn(0, 100),
            status = if (progress >= 100) "COMPLETED" else goal.status,
            completedAt = if (progress >= 100) LocalDateTime.now() else goal.completedAt,
            updatedAt = LocalDateTime.now()
        )

        return smartGoalRepository.save(updatedGoal)
    }
}
