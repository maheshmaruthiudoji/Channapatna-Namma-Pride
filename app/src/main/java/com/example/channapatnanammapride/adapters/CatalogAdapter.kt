package com.example.channapatnanammapride.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.models.CatalogToy

class CatalogAdapter(private val toys: List<CatalogToy>) : RecyclerView.Adapter<CatalogAdapter.CatalogViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatalogViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_catalog, parent, false)
        return CatalogViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatalogViewHolder, position: Int) = holder.bind(toys[position])

    override fun getItemCount(): Int = toys.size

    class CatalogViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(toy: CatalogToy) {
            itemView.findViewById<ImageView>(R.id.toyImage).setImageResource(toy.imageRes)
            itemView.findViewById<TextView>(R.id.toyName).text = toy.name
            itemView.findViewById<TextView>(R.id.toyStory).text = toy.story
        }
    }
}
