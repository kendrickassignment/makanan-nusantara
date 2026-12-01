package com.kendrick.makanannusantara

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Food(
    val name: String,
    val shortDescription: String,
    val origin: String,
    val ingredients: String,
    val description: String,
    val photo: Int
) : Parcelable
