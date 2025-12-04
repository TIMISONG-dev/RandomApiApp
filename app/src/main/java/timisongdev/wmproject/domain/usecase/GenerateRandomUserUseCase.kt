package timisongdev.wmproject.domain.usecase

import timisongdev.wmproject.domain.User
import timisongdev.wmproject.domain.UserRepository

class GenerateRandomUserUseCase(private val repo: UserRepository) {
    suspend operator fun invoke(gender: String?, nat: String?): Result<User> = try {
        Result.Success(repo.generateRandomUser(gender, nat))
    } catch (e: Exception) {
        Result.Failure(e)
    }
}