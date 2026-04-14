package com.example.roomdbtest.model

import com.google.gson.annotations.SerializedName

data class MasterDataResponse(

    @SerializedName("lstAccountHeads")
    val lstAccountHead: List<AccountHead>,

    @SerializedName("lstBank")
    val lstBanks: List<Bank>,

    @SerializedName("lstDisconnectionDet")
    val lstDisconnectionDet: List<DisconnectionDet>,

    @SerializedName("lstECDetails")
    val lstECDetails: List<EcDetails>,

    @SerializedName("lstFCDetails")
    val lstFCDetails: List<FcDetails>,

    @SerializedName("lstHolidays")
    val lstHolidays: List<Holidays>,

    @SerializedName("lstDLMSMeterDet")
    val lstMeterConfig : List<MeterConfig>
)
