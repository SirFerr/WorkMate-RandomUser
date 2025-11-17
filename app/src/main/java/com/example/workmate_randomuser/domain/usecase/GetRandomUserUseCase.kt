package com.example.workmate_randomuser.domain.usecase

import com.example.workmate_randomuser.domain.model.User
import com.example.workmate_randomuser.domain.repository.UserRepository
import javax.inject.Inject

class GetRandomUserUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(gender: String?, nat: String?): User =
        repository.generateUser(gender, nat)
}
