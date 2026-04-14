package com.example.roomdbtest.data.userRepo

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.roomdbtest.model.AccountHead
import com.example.roomdbtest.model.Bank
import com.example.roomdbtest.model.DisconnectionDet
import com.example.roomdbtest.model.EcDetails
import com.example.roomdbtest.model.FcDetails
import com.example.roomdbtest.model.Holidays
import com.example.roomdbtest.model.MeterConfig
import com.example.roomdbtest.model.User

@Database(
    entities = [User::class,
        AccountHead::class,
        Bank::class,
        DisconnectionDet::class,
        EcDetails::class,
        FcDetails::class,
        Holidays::class,
        MeterConfig::class],
    version = 1
)
abstract class UserDatabase: RoomDatabase() {
    abstract fun userDao(): UserDao
    companion object {
        private var INSTANCE: UserDatabase? = null

        fun getDatabase(context: Context): UserDatabase {
            val tempInstance = INSTANCE
            if (tempInstance != null) {
                return tempInstance
            }
            synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    UserDatabase::class.java,
                    "user_database"
                ).build()
                INSTANCE = instance
                return instance
            }
        }
    }
}