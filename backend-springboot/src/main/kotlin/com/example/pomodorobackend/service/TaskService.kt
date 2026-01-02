package com.example.pomodorobackend.service

import com.example.pomodorobackend.dto.TaskRequest
import com.example.pomodorobackend.model.Task
import com.example.pomodorobackend.repository.TaskRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class TaskService(private val taskRepository: TaskRepository) {

    fun getTasksByUserId(userId: String): List<Task> {
        return taskRepository.findByUserId(userId)
    }

    fun getTasksByType(userId: String, taskType: String): List<Task> {
        return taskRepository.findByUserIdAndTaskType(userId, taskType)
    }

    fun getTasksByStatus(userId: String, status: String): List<Task> {
        return taskRepository.findByUserIdAndStatus(userId, status)
    }

    fun getTaskById(id: Long): Task? {
        return taskRepository.findById(id).orElse(null)
    }

    fun createTask(request: TaskRequest): Task {
        val task = Task(
            userId = request.userId,
            title = request.title,
            description = request.description,
            taskType = request.taskType,
            priority = request.priority,
            status = request.status,
            dueDate = request.dueDate,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
        return taskRepository.save(task)
    }

    fun updateTask(id: Long, request: TaskRequest): Task? {
        val existingTask = taskRepository.findById(id).orElse(null) ?: return null

        val updatedTask = existingTask.copy(
            title = request.title,
            description = request.description,
            taskType = request.taskType,
            priority = request.priority,
            status = request.status,
            dueDate = request.dueDate,
            updatedAt = LocalDateTime.now()
        )

        return taskRepository.save(updatedTask)
    }

    fun deleteTask(id: Long) {
        taskRepository.deleteById(id)
    }

    fun completeTask(id: Long): Task? {
        val task = taskRepository.findById(id).orElse(null) ?: return null

        val completedTask = task.copy(
            status = "COMPLETED",
            completedAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )

        return taskRepository.save(completedTask)
    }
}
