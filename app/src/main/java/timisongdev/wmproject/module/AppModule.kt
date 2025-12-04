package timisongdev.wmproject.module

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import timisongdev.wmproject.domain.usecase.GenerateRandomUserUseCase
import timisongdev.wmproject.domain.usecase.GetAllUsersUseCase
import timisongdev.wmproject.domain.usecase.GetUserByIdUseCase
import timisongdev.wmproject.presentation.generate.GenerateUserViewModel
import timisongdev.wmproject.presentation.detail.UserDetailViewModel
import timisongdev.wmproject.presentation.list.UserListViewModel

val appModule = module {
    factory { GenerateRandomUserUseCase(get()) }
    factory { GetAllUsersUseCase(get()) }
    factory { GetUserByIdUseCase(get()) }

    viewModel { GenerateUserViewModel(get()) }
    viewModel { UserListViewModel(get()) }
    viewModel { parameters ->
        UserDetailViewModel(
            userId = parameters.get(),
            getUserByIdUseCase = get()
        )
    }
}