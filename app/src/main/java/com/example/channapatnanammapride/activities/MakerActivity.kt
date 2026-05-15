package com.example.channapatnanammapride.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.adapters.ArtisanAdapter
import com.example.channapatnanammapride.firebase.FirebaseRepository
import kotlinx.coroutines.launch

class MakerActivity : AppCompatActivity() {
    private val repo = FirebaseRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maker)
        val adapter = ArtisanAdapter(mutableListOf())
        findViewById<RecyclerView>(R.id.artisanRecycler).apply {
            layoutManager = LinearLayoutManager(this@MakerActivity)
            this.adapter = adapter
        }
        findViewById<Button>(R.id.openMapButton).setOnClickListener {
            startActivity(Intent(this, MapsActivity::class.java))
        }
        lifecycleScope.launch { adapter.submit(repo.getArtisans()) }
    }
}
