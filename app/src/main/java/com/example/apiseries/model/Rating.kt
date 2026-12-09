package com.example.apiseries.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Rating(
    val average: Double?
) : Parcelable