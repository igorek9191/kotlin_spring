package com.example.blog

import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.data.repository.CrudRepository

interface ArticleRepository : MongoRepository<Article, String> {
    fun findBySlug(slug: String): Article?
    fun findAllByOrderByAddedAtDesc(): Iterable<Article>
}

interface UserRepository : MongoRepository<User, String> {
    fun findByLogin(login: String): User?
}