package com.example.roomdbtest.model

import androidx.room.*
import com.google.gson.annotations.SerializedName

@Entity(tableName = "TBL_METER_CONFIG")
data class MeterConfig(

    @PrimaryKey
    @SerializedName("iDM_ID")
    @ColumnInfo(name = "DM_ID")
    val id: Int = 0,

    @SerializedName("sDlmsreqorder")
    @ColumnInfo(name = "DLMS_REQ_ORDER")
    val dlmsReqOrder: String,

    @SerializedName("sMeterBmd")
    @ColumnInfo(name = "METER_BMD")
    val meterBmd: String,

    @SerializedName("sMeterKvah")
    @ColumnInfo(name = "METER_KVAH")
    val meterKvah: String,

    @SerializedName("sMeterKwh")
    @ColumnInfo(name = "METER_KWH")
    val meterKwh: String,

    @SerializedName("sMeterName")
    @ColumnInfo(name = "METER_NAME")
    val meterName: String,

    @SerializedName("sMeterPDU")
    @ColumnInfo(name = "METER_PDU")
    val meterPdu: String,

    @SerializedName("sMeterScalarBmd")
    @ColumnInfo(name = "METER_SCALAR_BMD")
    val meterScalarBmd: String,

    @SerializedName("sMeterScalarKvah")
    @ColumnInfo(name = "METER_SCALAR_KVAH")
    val meterScalarKvah: String,

    @SerializedName("sMeterScalarKwh")
    @ColumnInfo(name = "METER_SCALAR_KWH")
    val meterScalarKwh: String,

    @SerializedName("sMeterScalarpf")
    @ColumnInfo(name = "METER_SCALAR_PF")
    val meterScalarPf: String,

    @SerializedName("sMeterSlNo")
    @ColumnInfo(name = "METER_SL_NO")
    val meterSlNo: String,

    @SerializedName("sMeterpf")
    @ColumnInfo(name = "METER_PF")
    val meterPf: String
)
