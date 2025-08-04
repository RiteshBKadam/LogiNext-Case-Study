package com.example.loginext.views

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TopAppBarLN(title: String, modifier: Modifier) {
    var value by remember { mutableStateOf("Search") }
    Column(modifier.fillMaxWidth().background(androidx.compose.ui.graphics.Color.Red)
        .padding(top=50.dp, start = 20.dp, bottom = 10.dp, end = 20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)){
        Row(modifier.padding(bottom = 10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)){
            Icon(imageVector = Icons.Default.Home, contentDescription = "Current Screen")
            Text(title, fontSize = 25.sp)
        }

        OutlinedTextField(value=value, onValueChange = { value=it },modifier= Modifier.background(androidx.compose.ui.graphics.Color.Gray)
            .fillMaxWidth(), leadingIcon = {Icon(imageVector = Icons.Default.Search, contentDescription = "searchBar")})
    }
}