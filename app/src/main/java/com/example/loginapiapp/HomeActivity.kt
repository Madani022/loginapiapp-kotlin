package com.example.loginapiapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.loginapiapp.adapter.PasienAdapter
import com.example.loginapiapp.network.RetrofitClient
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    private lateinit var rvPasien: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: PasienAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        rvPasien = findViewById(R.id.rvPasien)
        progressBar = findViewById(R.id.progressBar)
        val tvName = findViewById<TextView>(R.id.tvName)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Setup RecyclerView
        adapter = PasienAdapter()
        rvPasien.layoutManager = LinearLayoutManager(this)
        rvPasien.adapter = adapter

        // Ambil data user dari SharedPreferences
        val prefs = getSharedPreferences("auth", MODE_PRIVATE)
        val token = prefs.getString("token", "") ?: ""
        val userName = prefs.getString("name", "User") ?: "User"

        tvName.text = userName

        btnLogout.setOnClickListener {
            // Hapus token dan logout
            prefs.edit().clear().apply()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        // Fetch data pasien
        loadDataPasien(token)
    }

    private fun loadDataPasien(token: String) {
        lifecycleScope.launch {
            progressBar.visibility = View.VISIBLE
            try {
                // Tambahkan keyword "Bearer " di depan token untuk dikirim ke API
                val authHeader = "Bearer $token"
                val response = RetrofitClient.apiService.getPasien(authHeader)

                if (response.isSuccessful) {
                    val listPasien = response.body()?.data ?: emptyList()
                    adapter.setData(listPasien)
                    if (listPasien.isEmpty()) {
                        Toast.makeText(this@HomeActivity, "Data pasien kosong", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@HomeActivity, "Gagal mengambil data: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@HomeActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                progressBar.visibility = View.GONE
            }
        }
    }
}