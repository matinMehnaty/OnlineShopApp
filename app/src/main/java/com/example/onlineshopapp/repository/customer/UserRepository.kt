package com.example.onlineshopapp.repository.customer

import com.example.onlineshopapp.api.customer.UserApi
import com.example.onlineshopapp.models.ServiceResponse
import com.example.onlineshopapp.models.customer.User
import com.example.onlineshopapp.models.customer.UserVM
import com.example.onlineshopapp.repository.base.baseRepository
import dagger.hilt.android.scopes.ActivityScoped
import javax.inject.Inject

@ActivityScoped
class UserRepository @Inject constructor(private val api: UserApi) : baseRepository() {

    suspend fun getUserInfo(token: String): ServiceResponse<User> {
        return try {
            api.getUser(
                prepareToken(token)
            )//prepareToken give from baseRepository for check token that have "bearer"
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }

    suspend fun changePassword(token: String, data: UserVM): ServiceResponse<User> {
        return try {
            api.changePassword(prepareToken(token), data)
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }

    suspend fun update(token: String, data: UserVM): ServiceResponse<User> {
        return try {
            api.update(prepareToken(token), data)
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }

    suspend fun login(data: UserVM): ServiceResponse<UserVM> {
        return try {
            api.login(data)
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }

    suspend fun register(data: UserVM): ServiceResponse<User> {
        return try {
            api.register(data)
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }
}