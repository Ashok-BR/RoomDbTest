package com.example.roomdbtest.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomdbtest.data.userRepo.UserDatabase
import com.example.roomdbtest.model.MasterDataReq
import com.example.roomdbtest.model.MasterDataResponse
import com.example.roomdbtest.model.User
import com.example.roomdbtest.network.RetrofitClient
import com.example.roomdbtest.repo.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(application: Application): AndroidViewModel(application) {
    private val repository: UserRepository

    init {
        val dao = UserDatabase.getDatabase(application).userDao()
        repository = UserRepository(dao)
    }
    fun addUser(user: User) {
        viewModelScope.launch {
            repository.addUser(user)
        }
    }

    fun fetchUsers() {
        viewModelScope.launch {
            val list = repository.fetchUser()
            println(list)
        }
    }

    fun getMasterData() {
        viewModelScope.launch {
            val hashMap = HashMap<String, String>()
            hashMap["IsAlternateApp"] = "NO"
            hashMap["PackageName"] = "TRM"
            hashMap["sVersionNo"] = "13.4"
            hashMap["sIMEINo"] = "868033050737354"
            val masterDataResponse: MasterDataResponse = RetrofitClient.api.getMasterData(
                hashMap)
            println(masterDataResponse)
            insertAll(masterDataResponse)
        }
    }

    private fun insertAll(masterDataResponse: MasterDataResponse) {
        masterDataResponse.lstAccountHead.forEach {
            accountHead -> viewModelScope.launch {
                repository.addAccountHead(accountHead)
            }
        }
    }

}