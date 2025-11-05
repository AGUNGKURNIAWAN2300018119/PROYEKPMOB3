package com.PROYEK.proyekpmob

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Tag untuk Logcat, agar mudah difilter
    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- LIFECYCLE METHOD ---
        Log.d(TAG, "onCreate: Activity dibuat")
        Toast.makeText(this, "MainActivity: onCreate()", Toast.LENGTH_SHORT).show()

        val btnTambah: Button = findViewById(R.id.btn_tambah)
        btnTambah.setOnClickListener {
            // Pindah dari MainActivity ke ResultActivity
            val intent = Intent(this, ResultActivity::class.java)
            startActivity(intent)
        }
    }

    // --- LIFECYCLE METHOD ---
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: Activity mulai terlihat")
        Toast.makeText(this, "MainActivity: onStart()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: Activity aktif dan bisa digunakan")
        Toast.makeText(this, "MainActivity: onResume()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: Activity dijeda sementara")
        Toast.makeText(this, "MainActivity: onPause()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: Activity berhenti sementara")
        Toast.makeText(this, "MainActivity: onStop()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart: Activity dijalankan kembali")
        Toast.makeText(this, "MainActivity: onRestart()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: Activity dihancurkan oleh sistem")
        Toast.makeText(this, "MainActivity: onDestroy()", Toast.LENGTH_SHORT).show()
    }
}