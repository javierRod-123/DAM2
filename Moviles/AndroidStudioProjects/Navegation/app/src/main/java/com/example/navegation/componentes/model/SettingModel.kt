package com.example.navegation.componentes.model

import android.os.Parcelable
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class SettingModel(
    val id: String,
    val darkMode: Boolean
) : Parcelable