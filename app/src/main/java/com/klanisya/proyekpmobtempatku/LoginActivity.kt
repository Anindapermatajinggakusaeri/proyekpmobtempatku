// File: LoginActivity.kt
package com.klanisya.proyekpmobtempatku

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.klanisya.proyekpmobtempatku.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ketika tombol login ditekan
        binding.btnLogin.setOnClickListener {
            login()
        }
    }

    private fun login() {
        // Ambil data dari EditText
        val email = binding.etemail.text.toString()
        val password = binding.etpassword.text.toString()

        if (email.isNotEmpty() && password.isNotEmpty()) {

            // Pindah ke MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // Tutup login supaya tidak bisa kembali
            finish()

        } else {
            Toast.makeText(this, "Email dan password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
        }
    }
}
