package com.example.onlineshopapp.ui.screens

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.onlineshopapp.MainActivity
import com.example.onlineshopapp.SplashActivity
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel
import com.example.onlineshopapp.viewmodels.customer.UserViewmodel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun SplashScreen(
    splashActivity: SplashActivity,
    userEntityViewmodel: UserEntityViewmodel,
    userViewmodel: UserViewmodel = hiltViewModel()
) {

    var isLoading by remember { mutableStateOf(false) }

    if (!isLoading) {
        isLoading = true
        userViewmodel.getUserInfo { response ->
            if (response.status != "OK") {
                if (response.message!!.lowercase(Locale.ROOT).startsWith("failed to connect to")) {
                    Toast.makeText(
                        splashActivity,
                        "Unable to connect to server",
                        Toast.LENGTH_SHORT
                    )
                        .show()
                    return@getUserInfo
                } else if (response.message!!.lowercase().startsWith("expired token")) {
                    CoroutineScope(Dispatchers.IO).launch {
                        userEntityViewmodel.deleteAll()
                    }
                }
            }
            splashActivity.startActivity(Intent(splashActivity, MainActivity::class.java))
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Filled.ShoppingCart, contentDescription = "", modifier = Modifier.size(250.dp)
        )
        Spacer(Modifier.height(25.dp))
        CircularProgressIndicator()
    }
}