package com.example.roomdbtest.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "TBL_DISCONNECTION_DET")
data class DisconnectionDet(

    @SerializedName("iDC_ID")
    @ColumnInfo(name = "DC_ID")
    @PrimaryKey
    val iDC_ID: Int,

    @SerializedName("sDCCreatedOn")
    @ColumnInfo(name = "DC_CREATED_ON")
    val sDCCreatedOn: String,

    @SerializedName("sDCReason")
    @ColumnInfo(name = "DC_REASON")
    val sDC_Name: String
)
