package com.example.roomdbtest.model

import com.google.gson.annotations.SerializedName

data class MasterDataReq(
    @SerializedName("IsAlternateApp")
    val isAlternateApp: String = "NO",

    @SerializedName("PackageName")
    val packageName: String = "TRM",

    @SerializedName("sVersionNo")
    val versionNo: String = "13.4",

    @SerializedName("sIMEINo")
    val imeiNo: String = "868033050737354"
)
