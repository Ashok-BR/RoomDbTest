package com.example.roomdbtest.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity("TBL_HOLIDAYS")
data class Holidays(
    @SerializedName("iHl_Id")    @ColumnInfo(name = "HL_ID") @PrimaryKey
    val iHl_Id: Int,

    @SerializedName("sHl_Date")   @ColumnInfo(name = "HL_DATE")
    val sHl_Date: String,

    @SerializedName("sHl_Desc")    @ColumnInfo(name = "HL_DESC")
    val sHl_Desc: String,

    @SerializedName("sHl_Entry_Date")  @ColumnInfo(name = "HL_ENTRY_DATE")
    val sHl_Entry_Date: String,
)
