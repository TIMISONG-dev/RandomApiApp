package timisongdev.wmproject.data.remote

data class UserDto(
    val gender: String,
    val name: NameDto,
    val dob: DobDto,
    val nat: String,
    val picture: PictureDto
)