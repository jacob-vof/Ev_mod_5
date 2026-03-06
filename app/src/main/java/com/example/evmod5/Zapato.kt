package com.example.evmod5

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Zapato(
    val nombre: String,
    val precio: Double,
    val imagenUrl: String
) : Parcelable
