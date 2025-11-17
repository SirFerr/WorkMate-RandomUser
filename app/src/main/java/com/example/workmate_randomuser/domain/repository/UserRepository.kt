package com.example.workmate_randomuser.domain.repository

import com.example.workmate_randomuser.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    suspend fun generateUser(gender: String?, nat: String?): User

    fun getUsers(): Flow<List<User>>

    suspend fun getUserById(id: String): User?

    suspend fun deleteUser(id: String)

}
