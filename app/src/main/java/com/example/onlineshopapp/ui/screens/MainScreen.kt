package com.example.onlineshopapp.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.onlineshopapp.MainActivity
import com.example.onlineshopapp.db.viewmodels.BasketEntityViewmodel
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel
import com.example.onlineshopapp.ui.components.TopAppView
import com.example.onlineshopapp.utils.ThisApp

@Composable
fun MainScreen(mainActivity: MainActivity) {

    val navController = rememberNavController()
    var fullScreen by remember { mutableStateOf(false) }
    var showHomeButton by remember { mutableStateOf(false) }

    val basketViewModel =
        ViewModelProvider(mainActivity).get(BasketEntityViewmodel::class.java)
    val userEntityViewModel =
        ViewModelProvider(mainActivity).get(UserEntityViewmodel::class.java)
    basketViewModel.getAllBasketLive().observe(mainActivity) {
        basketViewModel.dataList.value = it
    }
    userEntityViewModel.getCurrentUser().observe(mainActivity) {
        userEntityViewModel.currentUser.value = it
    }
    Scaffold(
        topBar = {
            if (!fullScreen) TopAppView(
                navController,
                basketViewModel,
                userEntityViewModel,
                showHomeButton
            )
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(it)
        ) {
            composable("home") {
                fullScreen = false
                showHomeButton = false
                HomeScreen(navController)
            }

            composable("basket") {
                fullScreen = true
                showHomeButton = false
                BasketListScreen(navController, basketViewModel)
            }

            composable("proceedToPayment") {
                fullScreen = true
                showHomeButton = false
                UserPaymentScreen(navController, basketViewModel, mainActivity, userEntityViewModel)
            }

            composable(
                "invoice/{id}",
                deepLinks = listOf(navDeepLink { uriPattern = "app://onlineshopholosen.ir/{id}" }),
                arguments = listOf(navArgument("id") { type = NavType.LongType })
            ) { backStackEntry ->
                if (userEntityViewModel.currentUser.value != null) {
                    ThisApp.invoiceId = backStackEntry.arguments?.getLong("id")!!
                    ThisApp.token = userEntityViewModel.currentUser.value!!.token!!
                }
                fullScreen = true
                showHomeButton = true
                InvoiceScreen(navController, backStackEntry.arguments?.getLong("id"))
            }

            composable(
                "products/{categoryId}/{title}",
                arguments = listOf(
                    navArgument("categoryId") { type = NavType.LongType },
                    navArgument("title") { type = NavType.StringType }
                )
            ) { backStack ->
                fullScreen = false
                showHomeButton = false
                var id = backStack.arguments?.getLong("categoryId")
                var title = backStack.arguments?.getString("title")
                ThisApp.productCategoryId = id!!
                ProductsScreen(id, title!!, navController)
            }

            composable(
                "showProduct/{productId}",
                arguments = listOf(navArgument("productId") { type = NavType.LongType })
            ) { backStack ->
                fullScreen = true
                showHomeButton = false
                backStack.arguments?.getLong("productId").let {//if get product id
                    ShowProductScreen(it!!, navController, basketViewModel)
                }
            }

            composable("login") {
                fullScreen = true
                showHomeButton = false
                LoginScreen(navController, userEntityViewModel)
            }

            composable("dashboard") {
                fullScreen = true
                showHomeButton = false
                DashboardScreen(navController, userEntityViewModel)
            }
            composable("invoices") {
                fullScreen = true
                showHomeButton = false
                InvoiceListScreen(navController)
            }
            composable("editProfile") {
                fullScreen = true
                showHomeButton = false
                EditProfileScreen(navController, userEntityViewModel)
            }
            composable("changePassword") {
                fullScreen = true
                showHomeButton = false
                ChangePasswordScreen(navController, userEntityViewModel)
            }
        }
    }
}