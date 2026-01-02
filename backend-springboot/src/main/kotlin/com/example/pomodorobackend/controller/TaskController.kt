package com.example.pomodorobackend.controller

import com.example.pomodorobackend.dto.TaskRequest
import com.example.pomodorobackend.model.Task
import com.example.pomodorobackend.service.TaskService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tasks")
class TaskController(private val taskService: TaskService) {

    @GetMapping("/user/{userId}")
    fun getTasksByUser(@PathVariable userId: String): ResponseEntity<List<Task>> {
        val tasks = taskService.getTasksByUserId(userId)
        return ResponseEntity.ok(tasks)
    }

    @GetMapping("/user/{userId}/type/{taskType}")
    fun getTasksByType(
        @PathVariable userId: String,
        @PathVariable taskType: String
    ): ResponseEntity<List<Task>> {
        val tasks = taskService.getTasksByType(userId, taskType)
        return ResponseEntity.ok(tasks)
    }

    @GetMapping("/user/{userId}/status/{status}")
    fun getTasksByStatus(
        @PathVariable userId: String,
        @PathVariable status: String
    ): ResponseEntity<List<Task>> {
        val tasks = taskService.getTasksByStatus(userId, status)
        return ResponseEntity.ok(tasks)
    }

    @GetMapping("/{id}")
    fun getTaskById(@PathVariable id: Long): ResponseEntity<Task> {
        val task = taskService.getTaskById(id)
        return if (task != null) {
            ResponseEntity.ok(task)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun createTask(@RequestBody request: TaskRequest): ResponseEntity<Task> {
        val task = taskService.createTask(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(task)
    }

    @PutMapping("/{id}")
    fun updateTask(
        @PathVariable id: Long,
        @RequestBody request: TaskRequest
    ): ResponseEntity<Task> {
        val updatedTask = taskService.updateTask(id, request)
        return if (updatedTask != null) {
            ResponseEntity.ok(updatedTask)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deleteTask(@PathVariable id: Long): ResponseEntity<Unit> {
        taskService.deleteTask(id)
        return ResponseEntity.noContent().build()
    }

    @PatchMapping("/{id}/complete")
    fun completeTask(@PathVariable id: Long): ResponseEntity<Task> {
        val completedTask = taskService.completeTask(id)
        return if (completedTask != null) {
            ResponseEntity.ok(completedTask)
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
