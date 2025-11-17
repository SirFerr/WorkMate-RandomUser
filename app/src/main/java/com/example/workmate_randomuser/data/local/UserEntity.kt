package com.example.workmate_randomuser.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val firstName: String?,
    val lastName: String?,
    val gender: String?,
    val age: Int?,
    val email: String?,
    val phone: String?,
    val username: String?,
    val country: String?,
    val state: String?,
    val city: String?,
    val street: String?,
    val postcode: String?,
    val latitude: String?,
    val longitude: String?,
    val timezone: String?,
    val avatarLarge: String?,
    val avatarMedium: String?,
    val avatarThumb: String?,
    val nat: String?
)
