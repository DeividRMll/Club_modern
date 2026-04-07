package com.club.club_modern

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContentAdapter(
    private var items: List<ContentItem>
) : RecyclerView.Adapter<ContentAdapter.ContentViewHolder>() {

    fun updateData(newItems: List<ContentItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class ContentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvItemTitle: TextView = view.findViewById(R.id.tvItemTitle)
        val tvItemDescription: TextView = view.findViewById(R.id.tvItemDescription)
        val tvItemPrice: TextView = view.findViewById(R.id.tvItemPrice)
        val ivItemImage: ImageView = view.findViewById(R.id.ivItemImage)

        fun bind(item: ContentItem) {
            tvItemTitle.text = item.title
            tvItemDescription.text = item.description
            tvItemPrice.text = item.price
            ivItemImage.setBackgroundColor(Color.parseColor(item.imagePlaceholderColor))
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_content, parent, false)
        return ContentViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContentViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
