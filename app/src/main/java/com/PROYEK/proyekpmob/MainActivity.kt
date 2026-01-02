package com.PROYEK.proyekpmob

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.PROYEK.proyekpmob.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val list = ArrayList<LayananBengkel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup RecyclerView
        binding.rvLayanan.layoutManager = LinearLayoutManager(this)
        isiData()

        binding.rvLayanan.adapter = LayananAdapter(list) { selectedData ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("LAYANAN", selectedData)
            startActivity(intent)
        }

        // --- TAMBAHAN BARU: LOGIC TOMBOL MAPS ---
        binding.btnMaps.setOnClickListener {
            // Pindah ke MapsActivity
            val intent = Intent(this, MapsActivity::class.java)
            startActivity(intent)
        }

        // LOGIC TOMBOL LOGOUT
        binding.btnLogout.setOnClickListener {
            // Keluar dari Firebase
            com.google.firebase.auth.FirebaseAuth.getInstance().signOut()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun isiData() {
        // Ganti R.drawable.a, b, c sesuai gambar yang ada di folder drawable Anda
        list.add(LayananBengkel("Service Ringan", "Ganti oli, cek rem, servis karbu.", "Rp 150.000", R.drawable.a))
        list.add(LayananBengkel("Service Besar", "Turun mesin lengkap & pembersihan.", "Rp 450.000", R.drawable.b))
        list.add(LayananBengkel("Ganti Ban", "Ban tubeless depan belakang.", "Rp 300.000", R.drawable.c))
    }
}