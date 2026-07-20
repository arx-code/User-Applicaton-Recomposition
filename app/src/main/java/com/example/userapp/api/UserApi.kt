package com.example.userapp.api

import com.example.userapp.model.User
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface UserApi {

    @GET("rest/v1/users")
    suspend fun getAllUsers(
        @Header("apikey") apiKey: String
    ): List<User>

    @GET("rest/v1/users")
    suspend fun getUser(
        @Header("apikey") apiKey: String,
        @Query("id") id: String
    ): User

    @POST("rest/v1/users")
    suspend fun addUser(
        @Body user: User,
        @Header("apikey") apiKey: String
    )

    @DELETE("rest/v1/users")
    suspend fun deleteUser(
        @Header("apikey") apiKey: String,
        @Query("id") id: String
    )

    @PATCH("rest/v1/users")
    suspend fun updateUser(
        @Header("apikey") apiKey: String,
        @Query("id") id: String,
        @Body user: User
    )
}