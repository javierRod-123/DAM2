package com.example.navegation.componentes.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
import com.example.navegation.componentes.model.SettingModel

@Composable
fun SettingScreen(settingModel: SettingModel) {
    Text("SETTING: id: ${settingModel.id}, darkMode: ${settingModel.darkMode}", fontSize = 24.sp)
}