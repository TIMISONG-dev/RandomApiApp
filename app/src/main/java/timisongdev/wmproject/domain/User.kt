package timisongdev.wmproject.domain

import timisongdev.wmproject.data.local.UserEntity
import timisongdev.wmproject.data.remote.UserDto

data class User(
    val id: Long,
    val gender: String,
    val title: String,
    val firstName: String,
    val lastName: String,
    val fullName: String = "$title $firstName $lastName",
    val age: Int,
    val country: String,
    val dateOfBirth: String,
    val pictureLarge: String,
    val pictureThumbnail: String
)

fun UserEntity.toDomain() = User(
    id = id,
    gender = gender,
    title = title,
    firstName = firstName,
    lastName = lastName,
    age = age,
    country = country,
    dateOfBirth = dateOfBirth,
    pictureLarge = pictureLarge,
    pictureThumbnail = pictureThumbnail
)

fun User.toEntity() = UserEntity(
    id = id,
    gender = gender,
    title = title,
    firstName = firstName,
    lastName = lastName,
    age = age,
    country = country,
    dateOfBirth = dateOfBirth,
    pictureLarge = pictureLarge,
    pictureThumbnail = pictureThumbnail
)

fun UserDto.toDomain() = User(
    id = 0,
    gender = gender,
    title = name.title,
    firstName = name.first,
    lastName = name.last,
    age = dob.age,
    country = nat,
    dateOfBirth = dob.date.take(10),
    pictureLarge = picture.large,
    pictureThumbnail = picture.thumbnail
)