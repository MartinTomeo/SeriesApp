package com.example.apiseries.ui.common

import android.content.Context
import com.example.apiseries.R
import com.example.apiseries.model.Show

class ShowFormatter(private val context: Context) {

    fun formatTitle(show: Show?): String {
        return show?.name
            ?: context.getString(R.string.unknown_title)
    }

    fun formatYear(show: Show?): String {
        return show?.premiered?.take(4)
            ?: context.getString(R.string.unknown_year)
    }

    fun formatLanguage(show: Show?): String {
        return show?.language
            ?: context.getString(R.string.unknown_language)
    }

    fun formatMetadata(show: Show?): String {
        return context.getString(
            R.string.show_metadata,
            formatYear(show),
            formatLanguage(show)
        )
    }

    fun formatGenres(show: Show?): String {
        val genres = show?.genres
            .orEmpty()
            .filterNotNull()
            .filter { it.isNotBlank() }
            .joinToString(" · ")

        return genres.ifBlank {
            context.getString(R.string.no_genres)
        }
    }

    fun formatRating(show: Show?): String {
        return show?.rating?.average?.let {
            context.getString(R.string.show_rating, it.toString())
        } ?: context.getString(R.string.not_rated)
    }

    fun formatStatus(show: Show?): String {
        return show?.status
            ?: context.getString(R.string.unknown_status)
    }
}