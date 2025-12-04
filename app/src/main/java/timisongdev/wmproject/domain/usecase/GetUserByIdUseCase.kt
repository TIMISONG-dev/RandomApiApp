package timisongdev.wmproject.domain.usecase

import timisongdev.wmproject.domain.User
import timisongdev.wmproject.domain.UserRepository

class GetUserByIdUseCase(private val repo: UserRepository) {
    suspend operator fun invoke(id: Long): User? = repo.getUserById(id)
}