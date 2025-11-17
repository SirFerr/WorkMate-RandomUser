package com.example.workmate_randomuser.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workmate_randomuser.domain.model.User
import com.example.workmate_randomuser.domain.usecase.DeleteUserUseCase
import com.example.workmate_randomuser.domain.usecase.GetUserByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserDetailsState(val user: User? = null)

@HiltViewModel
class UserDetailsViewModel @Inject constructor(
    private val getUserByIdUseCase: GetUserByIdUseCase,
    private val deleteUserUseCase: DeleteUserUseCase
) : ViewModel() {


    private val _state = MutableStateFlow(UserDetailsState())
    val state = _state.asStateFlow()

    fun load(id: String) {
        viewModelScope.launch {
            _state.value = UserDetailsState(getUserByIdUseCase(id))
        }
    }

    fun deleteUser(onDeleted: () -> Unit) {
        viewModelScope.launch {
            state.value.user?.let { user ->
                deleteUserUseCase(user.id)
                onDeleted()
            }
        }
    }

}
