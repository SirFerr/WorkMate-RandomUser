package com.example.workmate_randomuser.data.repository

import com.example.workmate_randomuser.data.local.UserDao
import com.example.workmate_randomuser.data.mapper.toDomain
import com.example.workmate_randomuser.data.mapper.toEntity
import com.example.workmate_randomuser.data.remote.RandomUserApi
import com.example.workmate_randomuser.domain.model.User
import com.example.workmate_randomuser.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: RandomUserApi,
    private val dao: UserDao
) : UserRepository {

    override suspend fun generateUser(gender: String?, nat: String?): User {
        val normalizedGender = gender?.lowercase()?.takeIf { it != "any" }
        val normalizedNat = nat?.lowercase()?.takeIf { it != "any" }

        val dto = api.getRandomUser(normalizedGender, normalizedNat).results.first()
        val user = dto.toDomain()
        dao.insertUser(user.toEntity())
        return user
    }

    override fun getUsers(): Flow<List<User>> =
        dao.getUsers().map { it.map { entity -> entity.toDomain() } }

    override suspend fun getUserById(id: String): User? =
        dao.getUserById(id)?.toDomain()

    override suspend fun deleteUser(id: String) {
        dao.deleteUser(id)
    }

}
