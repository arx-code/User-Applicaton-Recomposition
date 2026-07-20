package com.example.userapp.api

import com.example.userapp.model.User


class UserRepository( private val api: UserApi) {

    suspend fun getAllUsers(apikey: String) : NetworkResponse<List<User>> {
        return try {
            val users = api.getAllUsers(apikey)

            NetworkResponse.Success(users)
        }catch (e: Exception){
            NetworkResponse.Error(e.message ?: "Unknown Error")
        }
    }

    suspend fun getUser(apikey: String, id: Long?) : NetworkResponse<User>{
        return try {
            val user = api.getUser(apikey,"eq.$id")
            NetworkResponse.Success(user)
        }catch (e: Exception){
            NetworkResponse.Error(e.message?:"User not found")
        }
    }

    suspend fun addUser(apikey: String, user: User): NetworkResponse<String>{
        return try {
            api.addUser(user = user, apiKey = apikey)
            NetworkResponse.Success("User Added Successfully")
        }catch (e: Exception){
            NetworkResponse.Error(e.message?: "Unable to Add User")
        }
    }

    suspend fun deleteUser(apikey: String, id: Int): NetworkResponse<String>{
        return try {
            api.deleteUser(apikey, "eq.$id")

            NetworkResponse.Success("User Deleted Successfully")

        } catch (e: Exception) {

            NetworkResponse.Error(e.message ?: "Unable to Delete User")

        }
    }

    suspend fun updateUser(apikey: String, id: Long?, user: User): NetworkResponse<String>{
        return try {
            api.updateUser(apikey,"eq.$id", user )

            NetworkResponse.Success("User Update Successfully")
        }catch (e: Exception){
            NetworkResponse.Error(e.message?:"Something went wrong")
        }
    }

}