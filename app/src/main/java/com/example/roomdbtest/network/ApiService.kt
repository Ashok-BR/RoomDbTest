package com.example.roomdbtest.network

import com.example.roomdbtest.model.MasterDataReq
import com.example.roomdbtest.model.MasterDataResponse
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {

    @POST("GetAllMasterDetails/")
    @Headers("Content-Type: application/json", "Authorization: 1234")
    suspend fun getMasterData(
        @Body masterDataReq: HashMap<String, String>
    ): MasterDataResponse
}