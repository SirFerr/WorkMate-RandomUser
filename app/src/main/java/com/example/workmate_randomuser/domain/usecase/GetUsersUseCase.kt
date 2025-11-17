package com.example.workmate_randomuser.domain.usecase

import com.example.workmate_randomuser.domain.model.User
import com.example.workmate_randomuser.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke(): Flow<List<User>> = repository.getUsers()
}
