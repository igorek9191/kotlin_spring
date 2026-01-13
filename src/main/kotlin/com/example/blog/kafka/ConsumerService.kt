package com.example.blog.kafka

import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service

@Service
class ConsumerService {

    @KafkaListener(topics = ["demo-topic"], groupId = "demo-group")
    fun listen(message: String) {
        println("Received: $message")
    }
}
