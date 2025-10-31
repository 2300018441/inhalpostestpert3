package com.inhalpert3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val fullName = findViewById<EditText>(R.id.etFullName)
        val username = findViewById<EditText>(R.id.etUsername)
        val age = findViewById<EditText>(R.id.etAge)
        val email = findViewById<EditText>(R.id.etEmail)
        val rbMale = findViewById<RadioButton>(R.id.rbMale)
        val rbFemale = findViewById<RadioButton>(R.id.rbFemale)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val name = fullName.text.toString()
            val user = username.text.toString()
            val userAge = age.text.toString()
            val userEmail = email.text.toString()
            val gender = when {
                rbMale.isChecked -> "Laki-laki"
                rbFemale.isChecked -> "Perempuan"
                else -> ""
            }

            // Validasi input
            if (name.isEmpty() || user.isEmpty() || userAge.isEmpty() || userEmail.isEmpty() ||
                password.text.isEmpty() || confirmPassword.text.isEmpty() || gender.isEmpty()
            ) {
                Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.text.toString() != confirmPassword.text.toString()) {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
                password.setText("")
                confirmPassword.setText("")
                return@setOnClickListener
            }

            // Kalau valid, kirim data ke ResultActivity
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("fullName", name)
            intent.putExtra("username", user)
            intent.putExtra("age", userAge)
            intent.putExtra("email", userEmail)
            intent.putExtra("gender", gender)
            startActivity(intent)
        }
    }
}
