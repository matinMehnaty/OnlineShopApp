package com.example.onlineshopapp.ui.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel
import com.example.onlineshopapp.ui.components.AdvancedButton
import com.example.onlineshopapp.ui.theme.Green
import com.example.onlineshopapp.ui.theme.LightBlue
import com.example.onlineshopapp.ui.theme.Orange
import com.example.onlineshopapp.ui.theme.Red
import com.example.onlineshopapp.utils.ThisApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(navController: NavHostController, userEntityViewModel: UserEntityViewmodel) {

    val currentUser by remember { mutableStateOf(userEntityViewModel.currentUser) }

    if (currentUser.value?.username == null) {
        Text("User not logged in")
        return
    } else {
        Column {
            Row {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    text = "User Profile",
                    textAlign = TextAlign.Center,
                    fontSize = 22.sp,
                    modifier = Modifier.padding(0.dp, 10.dp, 0.dp, 0.dp)
                )
                Spacer(modifier = Modifier.height(5.dp))
            }

            Row(Modifier.padding(20.dp)) {
                Card(
                    shape = RoundedCornerShape(25.dp),
                    colors = CardDefaults.cardColors(Color.LightGray)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "",
                        modifier = Modifier.size(70.dp),
                        tint = Color.White
                    )
                }
                Spacer(
                    modifier = Modifier
                        .width(15.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "${currentUser.value!!.firstname!!} ${currentUser.value!!.lastname}",
                        fontSize = 22.sp
                    )
                    Spacer(Modifier.height(5.dp))
                    Text(currentUser.value!!.username!!, fontSize = 18.sp, color = if (isSystemInDarkTheme())Color.LightGray else Color.DarkGray)
                }
                IconButton(onClick = {
                    ThisApp.token = currentUser.value!!.token!!
                    navController.navigate("editProfile")
                }) {
                    Icon(imageVector = Icons.Filled.Edit, contentDescription = "")
                }
            }
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                text = "Account",
                Modifier.padding(20.dp),
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )

            LazyColumn {
                item {
                    AdvancedButton(
                        "Invoices",
                        "Show Your Invoices",
                        LightBlue,
                        Icons.Outlined.Star
                    ) {
                        ThisApp.token = currentUser.value!!.token!!
                        ThisApp.userId = currentUser.value!!.userId
                        navController.navigate("invoices")
                    }
                    Spacer(Modifier.height(2.dp))
                    AdvancedButton(
                        "change password",
                        "change your password",
                        Green,
                        Icons.Outlined.Lock
                    ) {
                        ThisApp.token = currentUser.value!!.token!!
                        navController.navigate("changePassword")
                    }
                    Spacer(Modifier.height(2.dp))
                    AdvancedButton(
                        "Help and Feedback",
                        "About The Application",
                        Orange,
                        Icons.Outlined.Info
                    ) { }
                    Spacer(Modifier.height(2.dp))
                    AdvancedButton("Logout", "Logout", Red, Icons.AutoMirrored.Outlined.ExitToApp) {
                        CoroutineScope(Dispatchers.IO).launch {
                            userEntityViewModel.deleteAll()
                        }
                        navController.navigate("home")
                    }
                    Spacer(Modifier.height(2.dp))
                }
            }
        }
    }
}