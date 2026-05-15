package com.example.channapatnanammapride.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.models.Artisan

class ArtisanAdapter(private val artisans: MutableList<Artisan>) : RecyclerView.Adapter<ArtisanAdapter.ArtisanViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtisanViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_artisan, parent, false)
        return ArtisanViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArtisanViewHolder, position: Int) = holder.bind(artisans[position])

    override fun getItemCount(): Int = artisans.size

    fun submit(items: List<Artisan>) {
        artisans.clear()
        artisans.addAll(items)
        notifyDataSetChanged()
    }

    class ArtisanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(artisan: Artisan) {
            itemView.findViewById<TextView>(R.id.artisanName).text = artisan.name
            itemView.findViewById<TextView>(R.id.artisanLocation).text = "${artisan.workshop} - ${artisan.location}"
            val image = itemView.findViewById<ImageView>(R.id.artisanImage)
            if (artisan.photo.isBlank()) image.setImageResource(R.drawable.ic_artisan)
            else Glide.with(itemView).load(artisan.photo).placeholder(R.drawable.ic_artisan).into(image)
        }
    }
}
