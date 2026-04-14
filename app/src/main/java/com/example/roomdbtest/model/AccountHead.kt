package com.example.roomdbtest.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "TBLHEADMASTERDATA")
data class AccountHead(
    @SerializedName("iAcct_Id")
    @ColumnInfo(name = "HMD_RE_ID")
    @PrimaryKey
    val iAcct_Id: Int,

    @SerializedName("sAcct_Value")
    @ColumnInfo(name = "HMD_VALUE")
    val sAcct_Value: String,

    @SerializedName("sAcct_desc")
    @ColumnInfo(name = "HMD_DESC")
    val sAcct_Desc: String,
)
