package com.example.pomodorobackend.controller

import com.example.pomodorobackend.dto.SmartGoalRequest
import com.example.pomodorobackend.model.SmartGoal
import com.example.pomodorobackend.service.SmartGoalService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/goals")
class SmartGoalController(private val smartGoalService: SmartGoalService) {

    @GetMapping("/user/{userId}")
    fun getGoalsByUser(@PathVariable userId: String): ResponseEntity<List<SmartGoal>> {
        val goals = smartGoalService.getGoalsByUserId(userId)
        return ResponseEntity.ok(goals)
    }

    @GetMapping("/user/{userId}/status/{status}")
    fun getGoalsByStatus(
        @PathVariable userId: String,
        @PathVariable status: String
    ): ResponseEntity<List<SmartGoal>> {
        val goals = smartGoalService.getGoalsByStatus(userId, status)
        return ResponseEntity.ok(goals)
    }

    @GetMapping("/{id}")
    fun getGoalById(@PathVariable id: Long): ResponseEntity<SmartGoal> {
        val goal = smartGoalService.getGoalById(id)
        return if (goal != null) {
            ResponseEntity.ok(goal)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun createGoal(@RequestBody request: SmartGoalRequest): ResponseEntity<SmartGoal> {
        val goal = smartGoalService.createGoal(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(goal)
    }

    @PutMapping("/{id}")
    fun updateGoal(
        @PathVariable id: Long,
        @RequestBody request: SmartGoalRequest
    ): ResponseEntity<SmartGoal> {
        val updatedGoal = smartGoalService.updateGoal(id, request)
        return if (updatedGoal != null) {
            ResponseEntity.ok(updatedGoal)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deleteGoal(@PathVariable id: Long): ResponseEntity<Unit> {
        smartGoalService.deleteGoal(id)
        return ResponseEntity.noContent().build()
    }

    @PatchMapping("/{id}/progress")
    fun updateProgress(
        @PathVariable id: Long,
        @RequestParam progress: Int
    ): ResponseEntity<SmartGoal> {
        val updatedGoal = smartGoalService.updateProgress(id, progress)
        return if (updatedGoal != null) {
            ResponseEntity.ok(updatedGoal)
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
