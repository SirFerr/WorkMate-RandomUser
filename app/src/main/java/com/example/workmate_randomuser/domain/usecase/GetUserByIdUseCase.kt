package com.example.workmate_randomuser.domain.usecase

import com.example.workmate_randomuser.domain.model.User
import com.example.workmate_randomuser.domain.repository.UserRepository
import javax.inject.Inject

class GetUserByIdUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(id: String): User? =
        repository.getUserById(id)
}
