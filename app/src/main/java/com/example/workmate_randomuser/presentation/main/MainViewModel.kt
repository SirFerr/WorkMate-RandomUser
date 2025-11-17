package com.example.workmate_randomuser.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workmate_randomuser.domain.model.User
import com.example.workmate_randomuser.domain.usecase.GetRandomUserUseCase
import com.example.workmate_randomuser.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject


sealed class AppError(val uiMessage: String) {
    data object NoInternet : AppError("No internet connection")
    data object Timeout : AppError("The request timed out")
    data object WrongRequest : AppError("Invalid request parameters")
    data object ServerIssue : AppError("The server is temporarily unavailable")
    data object Unknown : AppError("An unknown error occurred. Please try again")
}

private fun Throwable.toAppError(): AppError = when (this) {
    is java.net.UnknownHostException,
    is java.net.ConnectException -> AppError.NoInternet

    is java.net.SocketTimeoutException -> AppError.Timeout

    is IllegalArgumentException -> AppError.WrongRequest

    is IllegalStateException -> AppError.ServerIssue

    else -> AppError.Unknown
}

data class MainUiState(
    val gender: String = "any",
    val nat: String = "any",
    val isLoading: Boolean = false,
    val error: AppError? = null,
    val users: List<User> = emptyList()
)


@HiltViewModel
class MainViewModel @Inject constructor(
    private val getRandomUserUseCase: GetRandomUserUseCase,
    getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _internalState = MutableStateFlow(MainUiState())

    val state: StateFlow<MainUiState> = combine(
        _internalState,
        getUsersUseCase()
    ) { currentState, dbUsers ->
        currentState.copy(users = dbUsers)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MainUiState())

    fun changeGender(value: String) {
        _internalState.update { it.copy(gender = value, error = null) }
    }

    fun changeNat(value: String) {
        _internalState.update { it.copy(nat = value, error = null) }
    }

    fun generate(onOpenDetails: (String) -> Unit) {
        viewModelScope.launch {
            _internalState.update { it.copy(isLoading = true, error = null) }

            try {
                val user = getRandomUserUseCase(
                    gender = state.value.gender,
                    nat = state.value.nat
                )

                _internalState.update { it.copy(isLoading = false) }
                onOpenDetails(user.id)

            } catch (e: Throwable) {
                _internalState.update {
                    it.copy(
                        isLoading = false,
                        error = e.toAppError()
                    )
                }
            }
        }
    }

    fun dismissError() {
        _internalState.update { it.copy(error = null) }
    }
}
