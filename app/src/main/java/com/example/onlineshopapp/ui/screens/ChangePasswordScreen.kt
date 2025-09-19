package com.example.onlineshopapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel
import com.example.onlineshopapp.models.customer.UserVM
import com.example.onlineshopapp.ui.theme.Dark
import com.example.onlineshopapp.viewmodels.customer.UserViewmodel

@Composable
fun ChangePasswordScreen(
    navController: NavController,
    userEntityViewModel: UserEntityViewmodel,
    userViewmodel: UserViewmodel = hiltViewModel()
) {
    var context = LocalContext.current
    val currentUser by remember { mutableStateOf(userEntityViewModel.currentUser) }

    var oldPassword by remember { mutableStateOf(TextFieldValue("")) }
    var oldPasswordError by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    var passwordError by remember { mutableStateOf(false) }
    var repeatedPassword by remember { mutableStateOf(TextFieldValue("")) }
    var repeatedPasswordError by remember { mutableStateOf(false) }


    Column {
        Row {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
            }
        }

        Column(Modifier.padding(20.dp)) {
            Text("Les's change your password", fontSize = 28.sp)
            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = oldPassword,
                onValueChange = {
                    oldPassword = it
                    oldPasswordError = false
                },
                label = { Text(text = "oldPassword") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                ),
                trailingIcon = {
                    if (oldPasswordError) {
                        Icon(
                            imageVector = Icons.Filled.Warning,
                            contentDescription = "error",
                            tint = Color.Red
                        )
                    }
                },
                isError = oldPasswordError,
                singleLine = true
            )
            if (oldPasswordError) {
                Text(text = "Please enter your oldPassword", color = Color.Red)
            }
            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = false
                },
                label = { Text(text = "New Password") },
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
                Text(text = "Please enter your New Password", color = Color.Red)
            }
            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = repeatedPassword,
                onValueChange = {
                    repeatedPassword = it
                    repeatedPasswordError = false
                },
                label = { Text(text = "Repeat Password") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                ),
                trailingIcon = {
                    if (repeatedPasswordError) {
                        Icon(
                            imageVector = Icons.Filled.Warning,
                            contentDescription = "error",
                            tint = Color.Red
                        )
                    }
                },
                isError = repeatedPasswordError,
                singleLine = true
            )
            if (repeatedPasswordError) {
                Text(text = "Please enter your Repeat Password", color = Color.Red)
            }
            Spacer(Modifier.height(30.dp))

            Button(
                onClick = {
                    if (oldPassword.text.isEmpty()) {
                        oldPasswordError = true
                    }
                    if (password.text.isEmpty()) {
                        passwordError = true
                    }
                    if (repeatedPassword.text.isEmpty()) {
                        repeatedPasswordError = true
                    }
                    if (repeatedPassword.text != password.text) {
                        repeatedPasswordError = true
                        passwordError = true
                    }
                    if (repeatedPassword.text == password.text && password == oldPassword) {
                        repeatedPasswordError = true
                        passwordError = true
                        Toast.makeText(
                            context,
                            "new password must be different of oldPassword",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    if (passwordError || oldPasswordError || repeatedPasswordError) return@Button

                    var data = UserVM(
                        id = currentUser.value!!.userId,
                        oldPassword = oldPassword.text,
                        password = password.text,
                        repeatPassword = repeatedPassword.text,
                        username = currentUser.value!!.username
                    )
                    userViewmodel.changePassword(data) { response ->
                        if (response.status == "OK") {
                            Toast.makeText(
                                context,
                                "your password is changed successfully!",
                                Toast.LENGTH_SHORT
                            ).show()
                            navController.navigate("dashboard")
                        } else {
                            Toast.makeText(
                                context,
                                "error: ${response.message}",
                                Toast.LENGTH_SHORT
                            )
                                .show()
                        }
                    }

                }, shape = RoundedCornerShape(15.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Dark)
            ) {
                Text(
                    text = "change password",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}