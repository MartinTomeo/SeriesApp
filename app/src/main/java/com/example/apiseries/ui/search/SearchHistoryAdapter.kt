package com.example.apiseries.ui.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apiseries.R
import com.example.apiseries.data.local.SearchHistoryEntity

class SearchHistoryAdapter(
    private var items: List<SearchHistoryEntity>,
    private val onItemClick: (SearchHistoryEntity) -> Unit = {}
) : RecyclerView.Adapter<SearchHistoryViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SearchHistoryViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)

        return SearchHistoryViewHolder(
            layoutInflater.inflate(
                R.layout.item_search_history, parent, false
            )
        )
    }

    override fun onBindViewHolder(
        holder: SearchHistoryViewHolder,
        position: Int
    ) {
        holder.render(items[position], onItemClick)
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newHistoryList: List<SearchHistoryEntity>) {
        items = newHistoryList
        notifyDataSetChanged()
    }
}