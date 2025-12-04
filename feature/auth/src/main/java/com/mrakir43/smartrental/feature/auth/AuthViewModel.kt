package com.mrakir43.smartrental.feature.auth

import androidx.lifecycle.viewModelScope
import com.mrakir43.smartrental.core.BaseViewModel
import com.mrakir43.smartrental.domain.model.User
import com.mrakir43.smartrental.domain.usecase.GetCurrentUserUseCase
import com.mrakir43.smartrental.domain.usecase.LoginUseCase
import com.mrakir43.smartrental.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null,
    val isLoginSuccess: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase
) : BaseViewModel<AuthState, Nothing>(AuthState()) {

    init {
        checkCurrentUser()
    }

    private fun checkCurrentUser() {
        viewModelScope.launch {
            getCurrentUserUseCase().collect { user ->
                updateState { it.copy(user = user) }
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true, error = null) }
            val result = loginUseCase(email, password)
            result.fold(
                onSuccess = {
                    updateState { it.copy(isLoading = false, isLoginSuccess = true) }
                },
                onFailure = { error ->
                    updateState { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun register(email: String, password: String, name: String, role: String) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true, error = null) }
            val result = registerUseCase(email, password, name, role)
            result.fold(
                onSuccess = {
                    updateState { it.copy(isLoading = false, isLoginSuccess = true) }
                },
                onFailure = { error ->
                    updateState { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun clearError() {
        updateState { it.copy(error = null) }
    }
}
