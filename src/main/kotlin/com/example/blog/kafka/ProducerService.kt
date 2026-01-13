package com.example.blog.kafka

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service

@Service
class ProducerService(
    @Autowired
    private val kafkaTemplate: KafkaTemplate<String, String>
) {
    fun send(message: String) {
        kafkaTemplate.send("demo-topic", message)
        println("Sent: $message")
    }
}
