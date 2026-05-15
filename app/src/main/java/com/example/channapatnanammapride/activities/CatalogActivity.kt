package com.example.channapatnanammapride.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.adapters.CatalogAdapter
import com.example.channapatnanammapride.firebase.DemoData

class CatalogActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)
        findViewById<RecyclerView>(R.id.catalogRecycler).apply {
            layoutManager = GridLayoutManager(this@CatalogActivity, 2)
            adapter = CatalogAdapter(DemoData.catalog)
        }
    }
}
