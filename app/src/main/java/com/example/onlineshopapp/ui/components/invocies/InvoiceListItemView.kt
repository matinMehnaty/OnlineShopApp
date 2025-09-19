package com.example.onlineshopapp.ui.components.invocies

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.onlineshopapp.models.invoices.Invoice
import com.example.onlineshopapp.ui.components.AdvancedButton
import com.example.onlineshopapp.ui.theme.Red

@Composable
fun InvoiceItemListView(invoice: Invoice, navController: NavController) {
    AdvancedButton(
        invoice.addDate!!,
        invoice.status!!,
        if (invoice.paymentDate!!.isEmpty()) Red else Color.Green,
        if (invoice.paymentDate!!.isEmpty()) Icons.Filled.Close else Icons.Filled.Check
    ) {
        navController.navigate("invoice/${invoice.id}")
    }
}