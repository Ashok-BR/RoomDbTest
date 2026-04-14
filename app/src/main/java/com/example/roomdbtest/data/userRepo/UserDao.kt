package com.example.roomdbtest.data.userRepo

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.roomdbtest.model.AccountHead
import com.example.roomdbtest.model.Bank
import com.example.roomdbtest.model.DisconnectionDet
import com.example.roomdbtest.model.EcDetails
import com.example.roomdbtest.model.FcDetails
import com.example.roomdbtest.model.Holidays
import com.example.roomdbtest.model.MeterConfig
import com.example.roomdbtest.model.User

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addUser(user: User)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addAccountHead(accountHead: AccountHead)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addBank(bank: Bank)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addDisconnectionDet(disconnectionDet: DisconnectionDet)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addEcDetails(ecDetails: EcDetails)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFcDetails(fcDetails: FcDetails)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addHolidays(holidays: Holidays)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addMeterConfig(meterConfig: MeterConfig)

    @Query("SELECT * FROM TBLBANK ORDER BY BANK_ID")
    suspend fun fetchUsers(): List<Bank>
}