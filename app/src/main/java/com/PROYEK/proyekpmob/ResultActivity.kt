package com.PROYEK.proyekpmob

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.PROYEK.proyekpmob.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari Intent
        val nama = intent.getStringExtra("NAMA")
        val nomor = intent.getStringExtra("NOMOR")
        val motor = intent.getStringExtra("MOTOR")
        val layanan = intent.getStringExtra("LAYANAN")
        val keluhan = intent.getStringExtra("KELUHAN")

        // Tampilkan
        val hasil = """
            Nama: $nama
            Nomor HP: $nomor
            Motor: $motor
            Jenis Layanan: $layanan
            Catatan: $keluhan
        """.trimIndent()

        binding.tvResult.text = hasil
    }
}