package com.setsuodu.myapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.setsuodu.myapp.data.ApiService
import com.setsuodu.myapp.data.LoginRequest
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LoginViewModel : ViewModel() {
    var token = mutableStateOf("")
    var loginState = mutableStateOf<LoginState>(LoginState.Idle)

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://your-backend-api.com/") // 替换为实际后端地址
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService = retrofit.create(ApiService::class.java)

    fun login(username: String, password: String) {
        viewModelScope.launch {
            loginState.value = LoginState.Loading
            try {
                val response = apiService.login(LoginRequest(username, password))
                if (response.success) {
                    token.value = response.token
                    loginState.value = LoginState.Success
                } else {
                    loginState.value = LoginState.Error(response.message ?: "登录失败")
                }
            } catch (e: Exception) {
                loginState.value = LoginState.Error(e.message ?: "网络错误")
            }
        }
    }
    fun loginTest(username: String, password: String) {
        viewModelScope.launch {
            loginState.value = LoginState.Loading
            if (username.isNotBlank() && password.isNotBlank()) {
                // 模拟成功登录，返回固定JWT token
                token.value = "mock_jwt_token_1234567890"
                loginState.value = LoginState.Success
            } else {
                loginState.value = LoginState.Error("用户名或密码不能为空")
            }
        }
    }
}

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Success : LoginState()
    data class Error(val message: String) : LoginState()
}