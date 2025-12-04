package timisongdev.wmproject.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.context.GlobalContext.get
import timisongdev.wmproject.domain.User
import timisongdev.wmproject.domain.usecase.GetUserByIdUseCase

class UserDetailViewModel(
    userId: Long,
    private val getUserByIdUseCase: GetUserByIdUseCase
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    init {
        viewModelScope.launch {
            _user.value = getUserByIdUseCase(userId)
        }
    }

    class Factory(
        private val userId: Long,
        private val getUserByIdUseCase: GetUserByIdUseCase
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return UserDetailViewModel(userId, getUserByIdUseCase) as T
        }
    }
}