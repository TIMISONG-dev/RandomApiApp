package timisongdev.wmproject.domain.usecase

import timisongdev.wmproject.domain.User
import timisongdev.wmproject.domain.UserRepository

class GetAllUsersUseCase(private val repo: UserRepository) {
    suspend operator fun invoke(): List<User> = repo.getAllUsers()
}