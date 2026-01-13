package com.example.blog

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.mongodb.core.MongoTemplate

@Configuration
class BlogConfiguration {

    @Autowired
    private lateinit var mongoTemplate: MongoTemplate

    @Bean
    fun mongoInitializer(
        userRepository: UserRepository,
        articleRepository: ArticleRepository
    ) = ApplicationRunner {

        println("Using MongoDB database: ${mongoTemplate.db.name}")

        // Создаём пользователя
        val johnDoe = userRepository.save(
            User(
                login = "johnDoe",
                firstname = "John",
                lastname = "Doe"
            )
        )

        // Создаём статьи с прямым указанием автора
        articleRepository.save(
            Article(
                title = "Lorem",
                headline = "Lorem",
                content = "dolor sit amet",
                author = johnDoe  // Передаём объект целиком
            )
        )

        articleRepository.save(
            Article(
                title = "Ipsum",
                headline = "Ipsum",
                content = "dolor sit amet",
                author = johnDoe
            )
        )
    }
}