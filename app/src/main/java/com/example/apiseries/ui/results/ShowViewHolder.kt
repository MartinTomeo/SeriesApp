package com.example.apiseries.ui.results


import com.example.apiseries.ui.common.ShowFormatter
import android.view.View
import androidx.recyclerview.widget.RecyclerView

import com.example.apiseries.databinding.ItemShowBinding

import com.example.apiseries.model.ShowSearchResult
import com.squareup.picasso.Picasso


class ShowViewHolder(view: View) :
    RecyclerView.ViewHolder(view) {

    private val binding = ItemShowBinding.bind(view)
    private val formatter = ShowFormatter(view.context)

    fun render(
        item: ShowSearchResult,
        onItemClick: (ShowSearchResult) -> Unit
    ) {
        val show = item.show

        binding.showTitle.text = formatter.formatTitle(show)
        binding.showMetadata.text = formatter.formatMetadata(show)
        binding.showGenres.text = formatter.formatGenres(show)
        binding.showRating.text = formatter.formatRating(show)

        loadImage(show?.image?.medium)

        binding.root.setOnClickListener {
            onItemClick(item)
        }
    }

    private fun loadImage(imageUrl: String?) {
        val fallback = android.R.drawable.ic_menu_gallery

        Picasso.get().cancelRequest(binding.showImage)

        if (!imageUrl.isNullOrBlank()) {
            Picasso.get()
                .load(imageUrl)
                .placeholder(fallback)
                .error(fallback)
                .into(binding.showImage)
        } else {
            binding.showImage.setImageResource(fallback)
        }
    }
}