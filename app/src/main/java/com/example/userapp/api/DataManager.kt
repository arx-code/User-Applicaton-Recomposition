package com.example.userapp.api

import android.annotation.SuppressLint
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.userapp.model.User
import com.example.userapp.model.screens


object DataManager{

    private val repository = UserRepository(RetrofitInstance.userApi)
    val ApiKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InZ5d3ZxcWN2bG9nb2pwaWJtaXBhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3ODI5NjM5MTUsImV4cCI6MjA5ODUzOTkxNX0.IcG47BOwHZELabkyeNE1wNRHAB5ECO8YA3sk3i2VRSg"


    var users by mutableStateOf<NetworkResponse<List<User>>>(NetworkResponse.Loading)
    var isUsersLoaded = mutableStateOf(false)

    suspend fun loadAllUser(){
            users = repository.getAllUsers(ApiKey)
            isUsersLoaded.value = true
    }

    var user by mutableStateOf<NetworkResponse<User>>(NetworkResponse.Loading)
    var isUserLoaded = mutableStateOf(false)

    suspend fun loadUser(id: Long?){
        user = repository.getUser(ApiKey,id)
        isUserLoaded.value = true
    }

    var message by mutableStateOf<NetworkResponse<String>>(NetworkResponse.Loading)
    var isMessageLoaded = mutableStateOf(false)

    suspend fun addUser(user: User){
        message = repository.addUser(ApiKey,user)
        isMessageLoaded.value = true
    }

    suspend fun updateUser(user: User){
        message = repository.updateUser(ApiKey,user.id, user)
        isMessageLoaded.value = true
    }

    suspend fun deleteUser(id: Int){
        message = repository.deleteUser(ApiKey,id)
        isMessageLoaded.value = true
    }

    var currentScreen = mutableStateOf(screens.userList)
    var currentUser: User? = null

    fun switchScreen(user: User?){
//        if(currentScreen.value == screens.userList){
//
//            currentUser = user
//            currentScreen.value = screens.userDetails
//        }else if (currentScreen.value == screens.userDetails){
//            currentScreen.value = screens.EditeUser
//        }
//        else{
//            currentScreen.value = screens.userList
//        }

        when(currentScreen.value){

            screens.userList -> {
                currentUser = user
                currentScreen.value = screens.userDetails
            }

            screens.userDetails ->{
                currentScreen.value = screens.EditeUser
            }

            else -> {
                currentScreen.value = screens.userList
            }
        }

    }

    fun openDetailsScreen(user: User){
        currentUser = user
        currentScreen.value = screens.userDetails
    }

    fun openEditScreen(){
        currentScreen.value = screens.EditeUser
    }

    fun backToList(){
        currentScreen.value = screens.userList
    }

    @SuppressLint("SuspiciousIndentation")
    suspend fun backToDetails(userID: Long?){
        loadUser(userID)

        // 2. Local reference to check the current state safely
        val currentResponse = user

        // 3. Extract data only if the network response is successful
        if (currentResponse is NetworkResponse.Success) {
            currentUser = currentResponse.data
        }else

        // 4. Switch screens
        currentScreen.value = screens.userDetails
    }

    fun openAddUser(){
        currentScreen.value = screens.addUser
    }
}