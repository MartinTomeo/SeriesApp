package com.example.apiseries.ui.results

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apiseries.R
import com.example.apiseries.model.ShowSearchResult

class ShowAdapter(
    private var payload: List<ShowSearchResult>,
    private val onItemClick: (ShowSearchResult) -> Unit
) : RecyclerView.Adapter<ShowViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ShowViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)

        return ShowViewHolder(layoutInflater.inflate(R.layout.item_show, parent, false))
    }

    override fun onBindViewHolder(
        holder: ShowViewHolder,
        position: Int
    ) {
        holder.render(payload[position], onItemClick)
    }

    override fun getItemCount(): Int = payload.size

    fun updateData(newData: List<ShowSearchResult>) {
        payload = newData
        notifyDataSetChanged()
    }
}