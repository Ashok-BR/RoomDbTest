package com.example.roomdbtest.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "TBL_EC_DETAILS")
data class EcDetails(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @SerializedName("sECFromUnits")
    @ColumnInfo("EC_FROM_UNITS")
    val fromUnits: Int,

    @SerializedName("sECToUnits")
    @ColumnInfo("EC_TO_UNITS")
    val toUnits: Int,

    @SerializedName("sECMinAmount")
    @ColumnInfo("EC_MIN_AMOUNT")
    val minAmount: Double,

    @SerializedName("sECRate")
    @ColumnInfo("EC_RATE")
    val ecRate: Double,

    @SerializedName("iTariffId")
    @ColumnInfo("TARIFF_ID")
    val tariffId: Int,

    @SerializedName("sECSequence")
    @ColumnInfo("EC_SEQUENCE")
    val sequence: Int
)
