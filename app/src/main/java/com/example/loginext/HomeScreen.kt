package com.example.loginext

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.toRoute
import com.example.loginext.utils.TopCard
import com.example.loginext.views.TopAppBarLN

@Composable
fun HomeScreen(navController: NavController){

    val scrollState= rememberScrollState()
    Scaffold(topBar = { TopAppBarLN(title = "Home", modifier = Modifier.wrapContentHeight())}, content = {
        Box(Modifier.padding(it)){
            Column(modifier = Modifier.fillMaxSize()) {
                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState), horizontalArrangement = Arrangement.spacedBy(15.dp)) {
                    TopCard(R.drawable.burgercombo, "Join Party", "$1")
                    TopCard(R.drawable.burgercombo, "Join Party", "$1")
                    TopCard(R.drawable.burgercombo, "Join Party", "$1")
                }
                Spacer(modifier = Modifier.width(10.dp))
//                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState)) {
//                    TopCard_2(R.drawable.burgercombo, "Join Party", "$1")
//                    TopCard_2(R.drawable.burgercombo, "Join Party", "$1")
//                    TopCard_2(R.drawable.burgercombo, "Join Party", "$1")
//                }
            }
        }
    })
}




