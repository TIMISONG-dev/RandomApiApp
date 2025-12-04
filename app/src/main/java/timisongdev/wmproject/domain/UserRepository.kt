package timisongdev.wmproject.domain

interface UserRepository {
    suspend fun generateRandomUser(gender: String?, nationality: String?): User
    suspend fun getAllUsers(): List<User>
    suspend fun getUserById(id: Long): User?
}