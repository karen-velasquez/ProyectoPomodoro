package com.example.pomodorobackend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PomodoroBackendApplication

fun main(args: Array<String>) {
    runApplication<PomodoroBackendApplication>(*args)
}
