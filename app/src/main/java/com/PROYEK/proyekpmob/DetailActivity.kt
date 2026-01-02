package com.PROYEK.proyekpmob

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.PROYEK.proyekpmob.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Terima data dari Main
        val data = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("LAYANAN", LayananBengkel::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("LAYANAN")
        }

        if (data != null) {
            binding.imgDetail.setImageResource(data.photo)
            binding.tvDetailName.text = data.nama
            binding.tvDetailPrice.text = data.harga
            binding.tvDetailDesc.text = data.deskripsi

            // TOMBOL LANJUT BOOKING
            binding.    btnBooking.setOnClickListener {
                val intent = Intent(this, BookingActivity::class.java)
                // Kita oper nama layanannya biar otomatis tahu mau booking apa
                intent.putExtra("NAMA_LAYANAN", data.nama)
                startActivity(intent)
            }
        }

        binding.btnBack.setOnClickListener { finish() }
    }
}