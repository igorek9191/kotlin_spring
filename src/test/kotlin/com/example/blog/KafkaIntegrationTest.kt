package com.example.blog

import com.example.blog.kafka.KafkaConfig
import com.example.blog.KafkaTestContainerConfig
import com.example.blog.kafka.ProducerService
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.autoconfigure.ImportAutoConfiguration
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.KafkaContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import org.testcontainers.utility.DockerImageName

@SpringBootTest
class KafkaIntegrationTest {

    @Test
    fun contextLoads() {
        // если контекст поднялся — значит KafkaTemplate создан
    }
}
