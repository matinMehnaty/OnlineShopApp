package com.example.onlineshopapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.onlineshopapp.db.viewmodels.BasketEntityViewmodel
import com.example.onlineshopapp.ui.components.BasketItemView
import com.example.onlineshopapp.ui.theme.Dark

@Composable
fun BasketListScreen(navController: NavHostController, basketViewModel: BasketEntityViewmodel) {

    var dataList by remember { mutableStateOf(basketViewModel.dataList) }

    var totalPriceLong: Long = 0
    for (item in dataList.value) {
        totalPriceLong += item.quantity * item.price!!
    }
    var totalPrice = remember { mutableLongStateOf(totalPriceLong) }

    //animation
    val animatedVisibleState =
        remember { MutableTransitionState(false) }.apply { targetState = true }

    LazyColumn {
        item {
            Row {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    AnimatedVisibility(
                        visibleState = animatedVisibleState,
                        enter = slideInVertically(
                            animationSpec = tween(500, 500), initialOffsetY = { -40 }
                        ) + fadeIn(animationSpec = tween(500, 500)),
                        exit = fadeOut()
                    ) {
                        Text(text = "Shopping Cart", textAlign = TextAlign.Center, fontSize = 22.sp)
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    if (dataList.value.isNotEmpty()) {
                        AnimatedVisibility(
                            visibleState = animatedVisibleState,
                            enter = slideInVertically(
                                animationSpec = tween(600), initialOffsetY = { -40 }
                            ) + fadeIn(animationSpec = tween(600)),
                            exit = fadeOut()
                        ) {
                            Text(
                                text = "${dataList.value.size} Items",
                                textAlign = TextAlign.Center,
                                fontSize = 16.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }

        item {
            if (dataList.value.isEmpty()) {
                AnimatedVisibility(
                    visibleState = animatedVisibleState,
                    enter = slideInVertically(
                        animationSpec = tween(600), initialOffsetY = { -40 }
                    ) + fadeIn(animationSpec = tween(600)),
                    exit = fadeOut()
                ) {
                    Column(
                        Modifier
                            .padding(20.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(20.dp))
                        Text(text = "Your Shopping Cart is empty!", fontSize = 24.sp)
                        Spacer(modifier = Modifier.height(40.dp))
                        Icon(
                            Icons.Filled.ShoppingCart,
                            contentDescription = "",
                            modifier = Modifier.size(250.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }
        }

        items(dataList.value.size) { index ->
            Spacer(Modifier.height(10.dp))
            AnimatedVisibility(
                visibleState = animatedVisibleState,
                enter = slideInVertically(
                    animationSpec = tween(1000), initialOffsetY = { -40 }
                ) + fadeIn(animationSpec = tween(1000)),
                exit = fadeOut()
            ) {
                BasketItemView(dataList.value[index], basketViewModel, totalPrice, navController)
            }
            Spacer(Modifier.height(5.dp))
        }

        item {
            if (dataList.value.isNotEmpty()) {
                Spacer(Modifier.height(15.dp))
                AnimatedVisibility(
                    visibleState = animatedVisibleState,
                    enter = slideInVertically(
                        animationSpec = tween(500, 1300), initialOffsetY = { -40 }
                    ) + fadeIn(animationSpec = tween(500, 1300)),
                    exit = fadeOut()
                ) {
                    Row {
                        Spacer(Modifier.width(20.dp))
                        Text(
                            text = "Total Price : ",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${totalPrice.value}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                    }
                }
                Spacer(Modifier.height(30.dp))
                Column(Modifier.padding(20.dp)) {
                    Spacer(modifier = Modifier.height(30.dp))
                    AnimatedVisibility(
                        visibleState = animatedVisibleState,
                        enter = slideInVertically(
                            animationSpec = tween(500, 1500), initialOffsetY = { -40 }
                        ) + fadeIn(animationSpec = tween(500, 1500)),
                        exit = fadeOut()
                    ) {
                        Button(
                            onClick = { navController.navigate("proceedToPayment") },
                            shape = RoundedCornerShape(15.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Dark)
                        ) {
                            Text(
                                text = "Proceed to Payment",
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                }
            }
        }
    }
}
