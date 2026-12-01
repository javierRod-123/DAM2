package com.example.navegation.componentes.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

// LoginScreen.kt
@Composable
fun LoginScreen(navigateToDetail: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(Color.Blue),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Text("LOGIN", fontSize = 30.sp)
        Spacer(Modifier.weight(1f))
        Button(onClick = navigateToDetail) { Text("Navegar") }
        Spacer(Modifier.weight(1f))
    }
}