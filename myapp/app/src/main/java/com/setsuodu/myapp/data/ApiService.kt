package com.setsuodu.myapp.data

import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/login") // 假设后端登录接口为 /api/login
    suspend fun login(@Body request: LoginRequest): LoginResponse
}