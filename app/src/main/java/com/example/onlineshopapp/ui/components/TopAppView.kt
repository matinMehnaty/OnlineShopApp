package com.example.onlineshopapp.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.onlineshopapp.db.viewmodels.BasketEntityViewmodel
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppView(
    navController: NavHostController,
    basketViewModel: BasketEntityViewmodel,
    userEntityViewModel: UserEntityViewmodel,
    showHomeButton: Boolean = false
) {
    //animation
    val animatedVisibleState =
        remember { MutableTransitionState(false) }.apply { targetState = true }

    TopAppBar(//use this composable
        title = {
            AnimatedVisibility(
                visibleState = animatedVisibleState,
                enter = slideInVertically(
                    animationSpec = tween(500), initialOffsetY = { -40 }
                ) + fadeIn(animationSpec = tween(500)),
                exit = fadeOut()
            ) {
                Text(text = "Online Shop")
            }
        },
        actions = {

            if (showHomeButton) {

                AnimatedVisibility(
                    visibleState = animatedVisibleState,
                    enter = slideInVertically(
                        animationSpec = tween(500, 500), initialOffsetY = { -40 }
                    ) + fadeIn(animationSpec = tween(500, 500)),
                    exit = fadeOut()
                ) {
                    IconButton(onClick = {
                        navController.navigate("home")
                    }) {
                        Icon(imageVector = Icons.Outlined.Home, contentDescription = "home")
                    }
                }
            }
            AnimatedVisibility(
                visibleState = animatedVisibleState,
                enter = slideInVertically(
                    animationSpec = tween(500, 500), initialOffsetY = { -40 }
                ) + fadeIn(animationSpec = tween(500, 500)),
                exit = fadeOut()
            ) {
                IconButton(onClick = { navController.navigate("basket") }) {
                    Box {
                        Icon(
                            imageVector = Icons.Filled.ShoppingCart,
                            contentDescription = ""
                        )
                        if (basketViewModel.dataList.value.isNotEmpty()) {
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .align(Alignment.TopEnd)
                                    .offset(x = 4.dp, y = (2 - 2).dp)
                                    .background(
                                        color = Color.Red,
                                        shape = RoundedCornerShape(50)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${basketViewModel.dataList.value.size}",
                                    color = Color.White,
                                    fontSize = 10.sp,
                                )
                            }
                        }
                    }
                }
            }
            AnimatedVisibility(
                visibleState = animatedVisibleState,
                enter = slideInVertically(
                    animationSpec = tween(500, 1000), initialOffsetY = { -40 }
                ) + fadeIn(animationSpec = tween(500, 1000)),
                exit = fadeOut()
            ) {
                IconButton(onClick = {
                    if (!userEntityViewModel.isLoggedIn()) {
                        navController.navigate("login")
                    } else {
                        navController.navigate("dashboard")
                    }
                }) {
                    Icon(imageVector = Icons.Outlined.Person, contentDescription = "")
                }
            }
        }
    )
}