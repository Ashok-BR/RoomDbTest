package com.example.roomdbtest.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "TBL_FC_DETAILS")
data class FcDetails(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @SerializedName("sFCFromLoad")
    @ColumnInfo("FC_FROM_UNITS")
    val fromUnits: Double,

    @SerializedName("sFCToLoad")
    @ColumnInfo("FC_TO_UNITS")
    val toUnits: Double,

    @SerializedName("sFCMinAmount")
    @ColumnInfo("FC_MIN_AMOUNT")
    val minAmount: Double,

    @SerializedName("sFCRate")
    @ColumnInfo("FC_RATE")
    val ecRate: Double,

    @SerializedName("iTariffId")
    @ColumnInfo("TARIFF_ID")
    val tariffId: Int,

    @SerializedName("sFCSequence")
    @ColumnInfo("FC_SEQUENCE")
    val sequence: Int
)