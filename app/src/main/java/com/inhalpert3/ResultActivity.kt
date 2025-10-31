package com.inhalpert3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // Ambil data dari Intent
        val fullName = intent.getStringExtra("fullName")
        val username = intent.getStringExtra("username")
        val age = intent.getStringExtra("age")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")

        // Tampilkan data ke TextView
        findViewById<TextView>(R.id.tvFullName).text = "Full Name: $fullName"
        findViewById<TextView>(R.id.tvUsername).text = "Username: $username"
        findViewById<TextView>(R.id.tvAge).text = "Age: $age"
        findViewById<TextView>(R.id.tvEmail).text = "Email: $email"
        findViewById<TextView>(R.id.tvGender).text = "Gender: $gender"

        // Tombol kembali ke MainActivity
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}
