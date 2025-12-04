package timisongdev.wmproject.data

import timisongdev.wmproject.data.local.UserDao
import timisongdev.wmproject.data.remote.RandomUserApi
import timisongdev.wmproject.domain.UserRepository
import timisongdev.wmproject.domain.toDomain
import timisongdev.wmproject.domain.User
import timisongdev.wmproject.domain.toEntity

class UserRepositoryImpl(
    private val api: RandomUserApi,
    private val dao: UserDao
) : UserRepository {
    override suspend fun getAllUsers(): List<User> {
        return dao.getAll().map { it.toDomain() }
    }

    suspend fun refreshRandomUser(gender: String?, nat: String?): User {
        val response = api.getRandomUser(gender, nat)
        val dto = response.results.first()
        val user = dto.toDomain()
        dao.insert(user.toEntity())
        val insertedId = dao.getLastInsertedId() ?: 0L
        return user.copy(id = insertedId)
    }

    override suspend fun generateRandomUser(gender: String?, nationality: String?): User {
        return refreshRandomUser(gender, nationality)
    }

    override suspend fun getUserById(id: Long): User? {
        return dao.getById(id)?.toDomain()
    }
}