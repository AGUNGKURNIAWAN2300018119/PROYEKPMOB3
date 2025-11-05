package com.PROYEK.proyekpmob

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    // Tag untuk Logcat
    private val TAG = "ResultActivity"

    // --- LIFECYCLE METHOD ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        Log.d(TAG, "onCreate: ResultActivity dibuat")
        Toast.makeText(this, "ResultActivity: onCreate()", Toast.LENGTH_SHORT).show()

        val btnKembali: Button = findViewById(R.id.btnKembali)
        btnKembali.setOnClickListener {
            // Kembali ke MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // Hancurkan ResultActivity agar tidak menumpuk di back stack
            finish()
        }
    }

    // --- LIFECYCLE METHOD ---
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: ResultActivity mulai terlihat")
        Toast.makeText(this, "ResultActivity: onStart()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: ResultActivity aktif dan siap digunakan")
        Toast.makeText(this, "ResultActivity: onResume()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: ResultActivity dijeda")
        Toast.makeText(this, "ResultActivity: onPause()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: ResultActivity berhenti sementara")
        Toast.makeText(this, "ResultActivity: onStop()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart: ResultActivity dijalankan kembali")
        Toast.makeText(this, "ResultActivity: onRestart()", Toast.LENGTH_SHORT).show()
    }

    // --- LIFECYCLE METHOD ---
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: ResultActivity dihancurkan")
        Toast.makeText(this, "ResultActivity: onDestroy()", Toast.LENGTH_SHORT).show()
    }
}