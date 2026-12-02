package com.example.navegation.componentes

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
import com.example.navegation.componentes.model.SettingModel
import kotlinx.serialization.Serializable

// Screens.kt
@kotlinx.serialization.Serializable
object Login
@Serializable
object Home

@Serializable
data class Detail(val id: String)

@Serializable
data class Settings(val settingModel: SettingModel)
