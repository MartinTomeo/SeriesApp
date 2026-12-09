package com.example.apiseries.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Show(
    val _links: Links?,
    val averageRuntime: Int?,
    val dvdCountry: Country?,
    val ended: String?,
    val externals: Externals?,
    val genres: List<String?>,
    val id: Int?,
    val image: Image?,
    val language: String?,
    val name: String?,
    val network: Network?,
    val officialSite: String?,
    val premiered: String?,
    val rating: Rating?,
    val runtime: Int?,
    val schedule: Schedule?,
    val status: String?,
    val summary: String?,
    val type: String?,
    val updated: Long?,
    val url: String?,
    val webChannel: WebChannel?,
    val weight: Int?
) : Parcelable