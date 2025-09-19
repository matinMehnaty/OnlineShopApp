package com.example.onlineshopapp.ui.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onlineshopapp.ui.theme.Red

@Composable
fun AdvancedButton(
    title: String,
    subTitle: String,
    iconBackgroundColor: Color,
    imageVector: ImageVector,
    onClick: () -> Unit
) {
    Card(elevation = CardDefaults.cardElevation(
        0.dp
    ), onClick = { onClick() }) {
        Row(Modifier.padding(20.dp)) {
            Card(
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier.padding(5.dp),
                colors = CardDefaults.cardColors(iconBackgroundColor)
            ) {
                Icon(
                    imageVector = imageVector,
                    contentDescription = "",
                    modifier = Modifier
                        .size(50.dp)
                        .padding(10.dp),
                    tint = Color.White
                )
            }
            Spacer(
                modifier = Modifier
                    .width(15.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    fontSize = 20.sp
                )
                Spacer(Modifier.height(5.dp))
                Text(subTitle, fontSize = 16.sp, color = if (isSystemInDarkTheme())Color.LightGray else Color.DarkGray)
            }
        }
    }
}