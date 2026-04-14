package com.example.roomdbtest.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "user_table")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int,

    val USER_ID: String,
    val USER_NAME: String,
    val USER_LOGIN_NAME: String,
    val USER_PASSWORD: String,
    val USER_ROLE_ID: String,
    val USER_OFF_CODE: String,
    val USER_CRON: String,
    val USER_OFFICE_NAME: String
)
