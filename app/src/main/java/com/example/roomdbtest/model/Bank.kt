package com.example.roomdbtest.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "TBLBANK")
data class Bank(

    @SerializedName("BankId")
    @ColumnInfo(name = "BANK_ID")
    @PrimaryKey
    val BankId: String,

    @SerializedName("BankName")
    @ColumnInfo(name = "BANK_NAME")
    val BankName: String
)
