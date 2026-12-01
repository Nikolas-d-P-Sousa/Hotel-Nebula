package com.example.hotelNebula

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

// Anotação principal que habilita a autoconfiguração do Spring Boot e varredura de componentes
@SpringBootApplication
class NebulahotelApplication

fun main(args: Array<String>) {
    // Inicializa a aplicação na porta configurada (8083)
    runApplication<NebulahotelApplication>(*args)
}