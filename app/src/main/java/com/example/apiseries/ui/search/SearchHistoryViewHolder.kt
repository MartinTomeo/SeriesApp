package com.example.apiseries.ui.search

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.apiseries.data.local.SearchHistoryEntity
import com.example.apiseries.databinding.ItemSearchHistoryBinding


class SearchHistoryViewHolder(view: View) :
    RecyclerView.ViewHolder(view) {

    private val binding = ItemSearchHistoryBinding.bind(view)

    fun render(
        item: SearchHistoryEntity,
        onItemClick: (SearchHistoryEntity) -> Unit
    ) {
        binding.showQuery.text = item.title

        binding.root.setOnClickListener {
            onItemClick(item)
        }
    }
}