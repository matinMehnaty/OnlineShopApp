package com.example.onlineshopapp.ui.components.products

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.onlineshopapp.ui.components.LoadingInRow
import com.example.onlineshopapp.viewmodels.products.ProductViewmodel

@Composable
fun ProductListView(viewmodel: ProductViewmodel = hiltViewModel(), navController: NavController) {

    //we don't use it

    var dataList by remember { mutableStateOf(viewmodel.dataList) }
    var isLoading by remember { mutableStateOf(viewmodel.isLoading) }

    Column {
        ProductFilterView()
        Spacer(modifier = Modifier.height(20.dp))
        if (isLoading.value) {
            LoadingInRow(
                Modifier
                    .fillMaxSize()
                    .height(200.dp)
            )
        } else {
            LazyRow {
                items(dataList.value.size) { index ->
                    ProductListItemView(dataList.value[index], navController )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }
    }
}