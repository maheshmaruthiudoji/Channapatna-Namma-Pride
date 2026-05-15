package com.example.channapatnanammapride.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.lifecycleScope
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.firebase.FirebaseRepository
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {
    private val repo = FirebaseRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        bindCard(R.id.verifyCard, VerifyActivity::class.java)
        bindCard(R.id.howCard, HowMadeActivity::class.java)
        bindCard(R.id.makerCard, MakerActivity::class.java)
        bindCard(R.id.catalogCard, CatalogActivity::class.java)
        bindCard(R.id.chatCard, ChatActivity::class.java)

        findViewById<Button>(R.id.seedButton).setOnClickListener {
            lifecycleScope.launch {
                try {
                    repo.seedDemoData()
                    Toast.makeText(this@HomeActivity, "Firebase demo data added", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this@HomeActivity, e.localizedMessage ?: "Could not seed Firebase", Toast.LENGTH_LONG).show()
                }
            }
        }

        findViewById<Button>(R.id.logoutButton).setOnClickListener {
            repo.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun bindCard(id: Int, target: Class<*>) {
        findViewById<CardView>(id).setOnClickListener { startActivity(Intent(this, target)) }
    }
}
