package com.example.roomdbtest

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.roomdbtest.databinding.ActivityMainBinding
import com.example.roomdbtest.model.User
import com.example.roomdbtest.viewModel.UserViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var mainBinding: ActivityMainBinding
    private lateinit var userViewModel: UserViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mainBinding.root)

        userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        mainBinding.btnSubmit.setOnClickListener {
            try {
                val firstName = mainBinding.etFirstName.text.toString()
                val lastName = mainBinding.etLastName.text.toString()
                val phoneNumber = mainBinding.etPhone.text.toString()
                val address = mainBinding.etAddress.text.toString()



                
//                userViewModel.addUser(User(0, firstName, lastName, phoneNumber, address))
                Toast.makeText(this@MainActivity, "inserted succesfully", Toast.LENGTH_SHORT).show()
                Log.i("Details", "first name: $firstName \n last name: $lastName phone no.: $phoneNumber \n address: $address")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        mainBinding.btnFetch.setOnClickListener {
//            userViewModel.fetchUsers()
            userViewModel.getMasterData()
        }
        mainBinding.btnFetchData.setOnClickListener {
            userViewModel.fetchUsers()
        }
    }
}