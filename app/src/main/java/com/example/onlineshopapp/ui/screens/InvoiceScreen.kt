package com.example.onlineshopapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.onlineshopapp.ui.components.AdvancedButton
import com.example.onlineshopapp.ui.components.LoadingInColumn
import com.example.onlineshopapp.ui.theme.LightBlue
import com.example.onlineshopapp.ui.theme.Red
import com.example.onlineshopapp.viewmodels.invoices.InvoiceItemViewmodel

@Composable
fun InvoiceScreen(
    navController: NavHostController,
    id: Long?,
    viewmodel: InvoiceItemViewmodel = hiltViewModel()
) {

    var invoice by remember { mutableStateOf(viewmodel.data) }
    var isLoading by remember { mutableStateOf(viewmodel.isLoading) }

    if (isLoading.value || invoice.value == null) {
        LoadingInColumn(Modifier.fillMaxSize())
    } else {
        Column() {
            Row {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    text = "Invoice",
                    textAlign = TextAlign.Center,
                    fontSize = 22.sp,
                    modifier = Modifier.padding(0.dp, 10.dp, 0.dp, 0.dp)
                )
                Spacer(modifier = Modifier.height(5.dp))
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .padding(5.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier.padding(5.dp),
                    colors = CardDefaults.cardColors(if (invoice.value!!.status == "NotPayed") Red else Color.Green)
                ) {
                    Icon(
                        imageVector = if (invoice.value!!.status == "NotPayed") Icons.Filled.Close else Icons.Filled.Check,
                        contentDescription = "",
                        modifier = Modifier
                            .size(200.dp)
                            .padding(30.dp),
                        tint = Color.White
                    )
                }
            }
            Column(Modifier.padding(25.dp)) {
                Spacer(Modifier.height(25.dp))
                Text(text = "Status : ${invoice.value!!.status}", fontSize = 21.sp)
                Spacer(Modifier.height(5.dp))
                Text(text = "Add Date : ${invoice.value!!.addDate}", fontSize = 21.sp)
                Spacer(Modifier.height(5.dp))
                if (!invoice.value!!.paymentDate.isNullOrEmpty()) {
                    Text(text = "Payment Date : ${invoice.value!!.paymentDate}", fontSize = 21.sp)
                    Spacer(Modifier.height(15.dp))
                }
                LazyColumn {
                    items(invoice.value!!.items!!.size) { index ->
                        AdvancedButton(
                            invoice.value!!.items!![index].product!!.title!!,
                            invoice.value!!.items!![index].quantity!!.toString(),
                            LightBlue,
                            Icons.AutoMirrored.Filled.List
                        ) {}
                    }
                }
            }
        }
    }
}