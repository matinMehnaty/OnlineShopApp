package com.example.onlineshopapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.onlineshopapp.ui.components.LoadingInColumn
import com.example.onlineshopapp.ui.components.invocies.InvoiceItemListView
import com.example.onlineshopapp.viewmodels.invoices.InvoiceViewmodel

@Composable
fun InvoiceListScreen(navController: NavController, viewmodel: InvoiceViewmodel = hiltViewModel()) {
    var dataList by remember { mutableStateOf(viewmodel.dataList) }
    var isLoading by remember { mutableStateOf(viewmodel.isLoading) }

    Column {
        Row {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text = "List Invoices",
                textAlign = TextAlign.Center,
                fontSize = 22.sp,
                modifier = Modifier.padding(0.dp, 10.dp, 0.dp, 0.dp)
            )
            Spacer(modifier = Modifier.height(5.dp))
        }
        LazyColumn(modifier = Modifier.padding(20.dp, 0.dp)) {

            items(dataList.value.size) { index ->
                //pagination
                viewmodel.onScrollPositionChange(index)
                if ((index + 1) >= (viewmodel.pageIndex.value * viewmodel.pageSize) && !viewmodel.isLoading.value) {
                    viewmodel.nextPage()
                }
                InvoiceItemListView(dataList.value[index], navController)
                Spacer(modifier = Modifier.height(10.dp))
            }
            if (isLoading.value) {
                item {
                    LoadingInColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    )
                }
            }
        }
    }
}