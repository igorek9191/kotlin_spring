package com.example.blog

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.LocalDateTime

@Document(collection = "users")
data class User(
    @Id val id: String? = null, // Для MongoDB используем String (ObjectId)
//    @Field(targetType = FieldType.ENCRYPTED)
    val login: String,
    val firstname: String,
    val lastname: String,
    val description: String? = null
)

@Document(collection = "articles")
data class Article(
    @Id val id: String? = null,
    val title: String,
    val headline: String,
    val content: String,
    val slug: String = title.toSlug(),
    val addedAt: LocalDateTime = LocalDateTime.now(),

    // Заменяем AggregateReference на DocumentReference
//    @DocumentReference(lazy = true)
    val author: User? = null
)