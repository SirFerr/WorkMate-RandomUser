package com.example.workmate_randomuser.data.mapper

import com.example.workmate_randomuser.data.local.UserEntity
import com.example.workmate_randomuser.domain.model.User

fun User.toEntity() = UserEntity(
    id = id,
    firstName = firstName,
    lastName = lastName,
    gender = gender,
    age = age,
    email = email,
    phone = phone,
    username = username,
    country = country,
    state = state,
    city = city,
    street = street,
    postcode = postcode,
    latitude = latitude,
    longitude = longitude,
    timezone = timezone,
    avatarLarge = avatarLarge,
    avatarMedium = avatarMedium,
    avatarThumb = avatarThumb,
    nat = nat
)

fun UserEntity.toDomain() = User(
    id = id,
    firstName = firstName,
    lastName = lastName,
    gender = gender,
    age = age,
    email = email,
    phone = phone,
    username = username,
    country = country,
    state = state,
    city = city,
    street = street,
    postcode = postcode,
    latitude = latitude,
    longitude = longitude,
    timezone = timezone,
    avatarLarge = avatarLarge,
    avatarMedium = avatarMedium,
    avatarThumb = avatarThumb,
    nat = nat
)
