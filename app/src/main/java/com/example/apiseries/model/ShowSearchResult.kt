package com.example.apiseries.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ShowSearchResult(
    val score: Double?,
    val show: Show?
) : Parcelable