package com.example.blog

import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.KafkaContainer
import org.testcontainers.utility.DockerImageName

object KafkaTestContainerConfig {

    private val kafka = KafkaContainer(
        DockerImageName.parse("confluentinc/cp-kafka:7.5.0")
    ).apply {
        start()   // ← ВАЖНО: запускаем ДО Spring Boot
    }

    @JvmStatic
    @DynamicPropertySource
    fun registerKafkaProperties(registry: DynamicPropertyRegistry) {
        registry.add("spring.kafka.bootstrap-servers") { kafka.bootstrapServers }
    }
}
