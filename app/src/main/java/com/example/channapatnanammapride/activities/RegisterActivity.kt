package com.example.channapatnanammapride.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.firebase.FirebaseRepository
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    private val repo = FirebaseRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val name = findViewById<EditText>(R.id.nameInput)
        val email = findViewById<EditText>(R.id.emailInput)
        val password = findViewById<EditText>(R.id.passwordInput)

        findViewById<Button>(R.id.registerButton).setOnClickListener {
            lifecycleScope.launch {
                try {
                    repo.register(name.text.toString().trim(), email.text.toString().trim(), password.text.toString())
                    Toast.makeText(this@RegisterActivity, "Welcome to Namma Pride", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@RegisterActivity, HomeActivity::class.java))
                    finish()
                } catch (e: Exception) {
                    Toast.makeText(this@RegisterActivity, e.localizedMessage ?: "Registration failed", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
