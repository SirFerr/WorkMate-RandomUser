package com.example.workmate_randomuser.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class RandomUserResponseDto(
    val results: List<UserDto>
)

@Serializable
data class UserDto(
    val gender: String?,
    val email: String?,
    val phone: String?,
    val nat: String?,
    val login: LoginDto,
    val name: NameDto,
    val dob: DobDto,
    val picture: PictureDto,
    val location: LocationDto
)

@Serializable
data class LoginDto(val uuid: String?, val username: String? = null)

@Serializable
data class NameDto(val first: String? = null, val last: String? = null)

@Serializable
data class DobDto(val age: Int? = null)

@Serializable
data class PictureDto(
    val large: String? = null,
    val medium: String? = null,
    val thumbnail: String? = null
)

@Serializable
data class LocationDto(
    val street: StreetDto? = null,
    val city: String? = null,
    val state: String? = null,
    val country: String? = null,
    val postcode: kotlinx.serialization.json.JsonElement? = null, // <-- FIX
    val coordinates: CoordinatesDto? = null,
    val timezone: TimeZoneDto? = null
)

@Serializable
data class StreetDto(val number: Int? = null, val name: String? = null)

@Serializable
data class CoordinatesDto(val latitude: String? = null, val longitude: String? = null)

@Serializable
data class TimeZoneDto(val offset: String? = null, val description: String? = null)
