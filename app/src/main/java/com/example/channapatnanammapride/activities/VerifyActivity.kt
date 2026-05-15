package com.example.channapatnanammapride.activities

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.firebase.FirebaseRepository
import kotlinx.coroutines.launch

class VerifyActivity : AppCompatActivity() {
    private val repo = FirebaseRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify)

        val toyIdInput = findViewById<EditText>(R.id.toyIdInput)
        val resultCard = findViewById<CardView>(R.id.resultCard)
        val artisanPhoto = findViewById<ImageView>(R.id.artisanPhoto)
        val resultText = findViewById<TextView>(R.id.resultText)

        findViewById<Button>(R.id.verifyButton).setOnClickListener {
            val toyId = toyIdInput.text.toString().trim()
            if (!toyId.matches(Regex("\\d{6}"))) {
                Toast.makeText(this, getString(R.string.enter_toy_id), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                val toy = repo.verifyToy(toyId)
                if (toy == null) {
                    resultCard.visibility = View.GONE
                    Toast.makeText(this@VerifyActivity, getString(R.string.invalid_id), Toast.LENGTH_LONG).show()
                } else {
                    resultCard.visibility = View.VISIBLE
                    resultText.text = "Authentic GI-style toy\n\nToy: ${toy.toyName}\nArtisan: ${toy.artisanName}\nWorkshop: ${toy.workshopName}\nToy ID: ${toy.toyId}"
                    if (toy.artisanImage.isBlank()) artisanPhoto.setImageResource(R.drawable.ic_artisan)
                    else Glide.with(this@VerifyActivity).load(toy.artisanImage).placeholder(R.drawable.ic_artisan).into(artisanPhoto)
                }
            }
        }
    }
}
