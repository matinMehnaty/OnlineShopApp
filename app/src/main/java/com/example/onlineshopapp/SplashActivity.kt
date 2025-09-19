package com.example.onlineshopapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel
import com.example.onlineshopapp.ui.screens.SplashScreen
import com.example.onlineshopapp.ui.theme.OnlineShopAppTheme
import com.example.onlineshopapp.utils.ThisApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            var isLogin by remember { mutableStateOf(false) }
            val userEntityViewModel =
                ViewModelProvider(this)[UserEntityViewmodel::class.java]
            userEntityViewModel.getCurrentUser().observe(this) {
                userEntityViewModel.currentUser.value = it
                if (it == null) {
                    isLogin = true
                }
            }

            OnlineShopAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(
                        modifier = Modifier.padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {

                        if (userEntityViewModel.currentUser.value != null || isLogin) {
                            if (userEntityViewModel.currentUser.value != null) {
                                SplashScreen(this, userEntityViewModel)
                                ThisApp.token = userEntityViewModel.currentUser.value!!.token!!
                            } else {
                                SplashScreen(this, userEntityViewModel)
                            }
                        }
                    }
                }
            }
        }
    }
}

