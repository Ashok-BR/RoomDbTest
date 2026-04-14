package com.example.roomdbtest.repo

import com.example.roomdbtest.data.userRepo.UserDao
import com.example.roomdbtest.model.AccountHead
import com.example.roomdbtest.model.Bank
import com.example.roomdbtest.model.DisconnectionDet
import com.example.roomdbtest.model.EcDetails
import com.example.roomdbtest.model.FcDetails
import com.example.roomdbtest.model.Holidays
import com.example.roomdbtest.model.MeterConfig
import com.example.roomdbtest.model.User

class UserRepository(private val userDao: UserDao) {

    suspend fun addUser(user: User) {
        userDao.addUser(user)
    }

    suspend fun fetchUser(): List<Bank> {
        return userDao.fetchUsers()
    }

    suspend fun addAccountHead(accountHead: AccountHead) {
        userDao.addAccountHead(accountHead)
    }

    suspend fun addBank(bank: Bank) {
        userDao.addBank(bank)
    }

    suspend fun addDisconnectionDet(disconnectionDet: DisconnectionDet) {
        userDao.addDisconnectionDet(disconnectionDet)
    }

    suspend fun addEcDetails(ecDetails: EcDetails) {
        userDao.addEcDetails(ecDetails)
    }

    suspend fun addFcDetails(fcDetails: FcDetails) {
        userDao.addFcDetails(fcDetails)
    }

     suspend fun addHolidays(holidays: Holidays) {
        userDao.addHolidays(holidays)
    }

     suspend fun addMeterConfig(meterConfig: MeterConfig) {
        userDao.addMeterConfig(meterConfig)
    }
}