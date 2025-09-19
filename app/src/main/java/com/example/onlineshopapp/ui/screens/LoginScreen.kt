package com.example.onlineshopapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel
import com.example.onlineshopapp.models.customer.UserVM
import com.example.onlineshopapp.ui.theme.Dark
import com.example.onlineshopapp.viewmodels.customer.UserViewmodel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavHostController,
    userEntityViewmodel: UserEntityViewmodel,
    userViewmodel: UserViewmodel = hiltViewModel()
) {
    var context = LocalContext.current
    var isLoading by remember { mutableStateOf(false) }

    var username by remember { mutableStateOf(TextFieldValue("")) }
    var usernameError by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    var passwordError by remember { mutableStateOf(false) }

    LazyColumn {
        item {
            Row {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
                }
            }
        }

        item {
            Column(Modifier.padding(20.dp)) {
                Text(text = "Let's sign you in.", fontSize = 28.sp)
                Spacer(Modifier.height(5.dp))
                Text("Welcome back", fontSize = 22.sp)
                Spacer(Modifier.height(5.dp))
                Text("You've been missed!", fontSize = 20.sp)
                Spacer(Modifier.height(5.dp))

                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                        usernameError = false
                    },
                    label = { Text(text = "Username") },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        if (usernameError) {
                            Icon(
                                imageVector = Icons.Filled.Warning,
                                contentDescription = "error",
                                tint = Color.Red
                            )
                        }
                    },
                    isError = usernameError,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                    )
                )
                if (usernameError) {
                    Text(text = "Please enter your Username", color = Color.Red)
                }
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(text = "Password") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Next
                    ),
                    trailingIcon = {
                        if (passwordError) {
                            Icon(
                                imageVector = Icons.Filled.Warning,
                                contentDescription = "error",
                                tint = Color.Red
                            )
                        }
                    },
                    isError = passwordError,
                    singleLine = true

                )
                if (passwordError) {
                    Text(text = "Please enter your Password", color = Color.Red)
                }
                Spacer(Modifier.height(10.dp))
                if (!isLoading) {
                    Button(
                        onClick = {
                            isLoading = true
                            if (username.text.isEmpty()) {
                                usernameError = true
                            }
                            if (password.text.isEmpty()) {
                                passwordError = true
                            }
                            if (passwordError || usernameError) return@Button
                            userViewmodel.login(
                                UserVM(
                                    username = username.text,
                                    password = password.text
                                )
                            ) { response ->
                                if (response.status == "OK") {
                                    val user = response.data!![0]
                                    CoroutineScope(Dispatchers.IO).launch {
                                        userEntityViewmodel.insert(user.convertToEntity())
                                    }
                                    Toast.makeText(
                                        context,
                                        "welcome back ${user.firstname}",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    navController.navigate("home")
                                }
                                isLoading = false
                            }
                        },
                        shape = RoundedCornerShape(15.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Dark)
                    ) {
                        Text(
                            text = "Login",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}