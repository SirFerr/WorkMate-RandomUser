package com.example.workmate_randomuser.data.mapper

import com.example.workmate_randomuser.data.remote.dto.UserDto
import com.example.workmate_randomuser.domain.model.User
import kotlinx.serialization.json.JsonElement

fun UserDto.toDomain(): User = User(
    id = login.uuid ?: "",
    firstName = name.first,
    lastName = name.last,
    gender = gender,
    age = dob.age,
    email = email,
    phone = phone,
    username = login.username,
    country = location.country,
    state = location.state,
    city = location.city,
    street = buildStreet(location.street?.number, location.street?.name),
    postcode = extractPostcode(location.postcode),
    latitude = location.coordinates?.latitude,
    longitude = location.coordinates?.longitude,
    timezone = location.timezone?.description,
    avatarLarge = picture.large,
    avatarMedium = picture.medium,
    avatarThumb = picture.thumbnail,
    nat = nat
)

internal fun extractPostcode(value: JsonElement?): String? =
    value?.toString()?.replace("\"", "")

internal fun buildStreet(number: Int?, name: String?): String? {
    if (number == null && name.isNullOrBlank()) return null
    return listOfNotNull(number?.toString(), name).joinToString(" ")
}
