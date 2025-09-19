package com.example.onlineshopapp.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.onlineshopapp.MainActivity
import com.example.onlineshopapp.db.viewmodels.BasketEntityViewmodel
import com.example.onlineshopapp.db.viewmodels.UserEntityViewmodel
import com.example.onlineshopapp.models.customer.UserVM
import com.example.onlineshopapp.models.invoices.InvoiceItem
import com.example.onlineshopapp.models.invoices.PaymentTransaction
import com.example.onlineshopapp.ui.theme.Dark
import com.example.onlineshopapp.viewmodels.customer.UserViewmodel
import com.example.onlineshopapp.viewmodels.invoices.TransactionViewmodel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun UserPaymentScreen(
    navController: NavController,
    basketViewmodel: BasketEntityViewmodel,
    mainActivity: MainActivity,
    userEntityViewmodel: UserEntityViewmodel,
    transactionViewModel: TransactionViewmodel = hiltViewModel(),
    userViewmodel: UserViewmodel = hiltViewModel()
) {

    var context = LocalContext.current
    var isLoading by remember { mutableStateOf(false) }
    val currentUser by remember { mutableStateOf(userEntityViewmodel.currentUser) }
    val isLoggedIn by remember { mutableStateOf(userEntityViewmodel.currentUser.value != null) }

    var firstName by remember { mutableStateOf(TextFieldValue(if (isLoggedIn) currentUser.value!!.firstname!! else "")) }
    var firstNameError by remember { mutableStateOf(false) }
    var lastName by remember { mutableStateOf(TextFieldValue(if (isLoggedIn) currentUser.value!!.lastname!! else "")) }
    var lastNameError by remember { mutableStateOf(false) }
    var phone by remember { mutableStateOf(TextFieldValue(if (isLoggedIn) currentUser.value!!.phone!! else "")) }
    var phoneError by remember { mutableStateOf(false) }
    var postalCode by remember { mutableStateOf(TextFieldValue(if (isLoggedIn) currentUser.value!!.postalCode!! else "")) }
    var postalCodeError by remember { mutableStateOf(false) }
    var address by remember { mutableStateOf(TextFieldValue(if (isLoggedIn) currentUser.value!!.address!! else "")) }
    var addressError by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf(TextFieldValue(if (isLoggedIn) currentUser.value!!.username!! else "")) }
    var usernameError by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    var passwordError by remember { mutableStateOf(false) }

    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = ""
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = "Complete Your Information",
                textAlign = TextAlign.Center,
                fontSize = 18.sp
            )
        }
        LazyColumn {
            item {
                Column(Modifier.padding(20.dp)) {
                    OutlinedTextField(
                        value = firstName,
                        onValueChange = {
                            firstName = it
                            firstNameError = false
                        },
                        label = { Text(text = "First Name") },
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            if (firstNameError) {
                                Icon(
                                    imageVector = Icons.Filled.Warning,
                                    contentDescription = "error",
                                    tint = Color.Red
                                )
                            }
                        },
                        isError = firstNameError,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        )
                    )
                    if (firstNameError) {
                        Text(text = "Please enter your First Name", color = Color.Red)
                    }
                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = lastName,
                        onValueChange = {
                            lastName = it
                            lastNameError = false
                        },
                        label = { Text(text = "Last Name") },
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            if (lastNameError) {
                                Icon(
                                    imageVector = Icons.Filled.Warning,
                                    contentDescription = "error",
                                    tint = Color.Red
                                )
                            }
                        },
                        isError = lastNameError,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        )
                    )
                    if (lastNameError) {
                        Text(text = "Please enter your Last Name", color = Color.Red)
                    }
                    Spacer(Modifier.height(10.dp))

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
                        ),
                        enabled = currentUser.value == null
                    )
                    if (usernameError) {
                        Text(text = "Please enter your Username", color = Color.Red)
                    }
                    Spacer(Modifier.height(10.dp))

                    if (currentUser.value == null) {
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
                    }

                    OutlinedTextField(
                        value = phone,
                        onValueChange = {
                            phone = it
                            phoneError = false
                        },
                        label = { Text(text = "Phone") },
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            if (phoneError) {
                                Icon(
                                    imageVector = Icons.Filled.Warning,
                                    contentDescription = "error",
                                    tint = Color.Red
                                )
                            }
                        },
                        isError = phoneError,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Phone,
                            imeAction = ImeAction.Next
                        )
                    )
                    if (phoneError) {
                        Text(text = "Please enter your Phone", color = Color.Red)
                    }
                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = postalCode,
                        onValueChange = {
                            postalCode = it
                            postalCodeError = false
                        },
                        label = { Text(text = "PostalCode") },
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            if (postalCodeError) {
                                Icon(
                                    imageVector = Icons.Filled.Warning,
                                    contentDescription = "error",
                                    tint = Color.Red
                                )
                            }
                        },
                        isError = postalCodeError,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        )
                    )
                    if (postalCodeError) {
                        Text(text = "Please enter your PostalCode", color = Color.Red)
                    }
                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = address,
                        onValueChange = {
                            address = it
                            addressError = false
                        },
                        label = { Text(text = "Address") },
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            if (addressError) {
                                Icon(
                                    imageVector = Icons.Filled.Warning,
                                    contentDescription = "error",
                                    tint = Color.Red
                                )
                            }
                        },
                        isError = addressError,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text
                        )
                    )
                    if (addressError) {
                        Text(text = "Please enter your Address", color = Color.Red)
                    }
                    Spacer(Modifier.height(10.dp))

                    if (!isLoading) {
                        Button(
                            onClick = {
                                if (firstName.text.isEmpty()) {
                                    firstNameError = true
                                }
                                if (lastName.text.isEmpty()) {
                                    lastNameError = true
                                }
                                if (username.text.isEmpty()) {
                                    usernameError = true
                                }
                                if (password.text.isEmpty() && currentUser.value == null) {
                                    passwordError = true
                                }
                                if (address.text.isEmpty()) {
                                    addressError = true
                                }
                                if (phone.text.isEmpty()) {
                                    phoneError = true
                                }
                                if (postalCode.text.isEmpty()) {
                                    postalCodeError = true
                                }
                                if (firstNameError || lastNameError || usernameError || passwordError || addressError || phoneError || postalCodeError) {
                                    return@Button
                                }
                                //make data for payment request
                                var userInfo = UserVM(
                                    id = if (currentUser.value == null) null else currentUser.value!!.userId,
                                    customerId = if (currentUser.value == null) null else currentUser.value!!.customerId,
                                    username = username.text,
                                    password = password.text,
                                    firstname = firstName.text,
                                    lastname = lastName.text,
                                    phone = phone.text,
                                    address = address.text,
                                    postalCode = postalCode.text

                                )

                                var items = ArrayList<InvoiceItem>()
                                basketViewmodel.dataList.value.forEach {
                                    items.add(InvoiceItem.convertFromBasket(it))
                                }

                                var request = PaymentTransaction(items, userInfo)
                                isLoading = true
                                transactionViewModel.goToPayment(request) { response ->
                                    if (response.status == "OK" && response.data!!.isNotEmpty()) {

                                        if (currentUser.value == null) {
                                            userViewmodel.login(
                                                UserVM(
                                                    username = username.text,
                                                    password = password.text
                                                )
                                            ) { userResponse ->
                                                if (userResponse.status == "OK") {
                                                    val user = userResponse.data!![0]
                                                    CoroutineScope(Dispatchers.IO).launch {
                                                        userEntityViewmodel.insert(user.convertToEntity())
                                                    }
                                                }
                                            }
                                        }
                                        CoroutineScope(Dispatchers.IO).launch {
                                            basketViewmodel.deleteAll()
                                            mainActivity.finish()
                                        }
                                        val intent =
                                            Intent(
                                                Intent.ACTION_VIEW,
                                                Uri.parse(response.data!![0])
                                            )
                                        context.startActivity(intent)
                                    } else if (response.message!!.isNotEmpty()) {
                                        Toast.makeText(
                                            context,
                                            response.message!!,
                                            Toast.LENGTH_SHORT
                                        )
                                            .show()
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
                                text = "\$Pay",
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                    if (isLoading) {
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
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}
