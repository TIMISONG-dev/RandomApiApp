package timisongdev.wmproject.presentation.generate

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timisongdev.wmproject.domain.User
import timisongdev.wmproject.domain.usecase.GenerateRandomUserUseCase
import timisongdev.wmproject.domain.usecase.Result

data class GenerateUserUiState(
    val isLoading: Boolean = false,
    val generatedUser: User? = null,
    val error: String? = null
)

class GenerateUserViewModel(
    private val generateRandomUserUseCase: GenerateRandomUserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(GenerateUserUiState())
    val uiState: StateFlow<GenerateUserUiState> = _uiState.asStateFlow()

    fun generateUser(gender: String?, nationality: String?) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null, generatedUser = null)

            val result = generateRandomUserUseCase(gender, nationality)

            _uiState.value =
                when (result) {
                    is Result.Success -> {
                        _uiState.value.copy(
                            isLoading = false,
                            generatedUser = result.data
                        )
                    }
                    is Result.Failure -> {
                        _uiState.value.copy(
                            isLoading = false,
                            error = result.exception.message ?: "Failed to generate user"
                        )
                    }
            }
        }
    }
}