package com.example.channapatnanammapride.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.adapters.ChatAdapter
import com.example.channapatnanammapride.models.ChatMessage

class ChatActivity : AppCompatActivity() {
    private lateinit var adapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)
        adapter = ChatAdapter(mutableListOf(ChatMessage("Namaskara. Ask me about lac, hale wood, GI tags, artisans, or toy care.", false)))
        val recycler = findViewById<RecyclerView>(R.id.chatRecycler)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        val input = findViewById<EditText>(R.id.chatInput)
        findViewById<Button>(R.id.sendButton).setOnClickListener {
            val query = input.text.toString().trim()
            if (query.isBlank()) return@setOnClickListener
            adapter.add(ChatMessage(query, true))
            adapter.add(ChatMessage(answer(query), false))
            recycler.scrollToPosition(adapter.itemCount - 1)
            input.text.clear()
        }
    }

    private fun answer(query: String): String {
        val q = query.lowercase()
        return when {
            "lac" in q -> "Lac is a natural resin used with vegetable pigments to give Channapatna toys their glossy, non-toxic color."
            "wood" in q || "hale" in q -> "Traditional makers use hale wood, season it, turn it on a lathe, smooth it, and polish it with lac dye."
            "gi" in q || "authentic" in q -> "The verification ID links a toy to a maker record, helping buyers protect the Channapatna GI heritage from imitations."
            "care" in q || "clean" in q -> "Wipe toys with a soft dry cloth, avoid soaking, and keep them away from harsh chemical cleaners."
            "artisan" in q || "maker" in q -> "The Meet the Maker section lists workshops around Channapatna and opens their map pins."
            else -> "Channapatna toys are hand-crafted wooden toys from Karnataka, known for natural lac colors, smooth finish, and cultural storytelling."
        }
    }
}
