package com.PROYEK.proyekpmob

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.PROYEK.proyekpmob.databinding.ActivityBookingBinding
import com.google.firebase.database.DatabaseReference // Import Firebase
import com.google.firebase.database.FirebaseDatabase // Import Firebase

class BookingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookingBinding
    private lateinit var database: DatabaseReference // Variabel Database

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Inisialisasi Firebase (Folder "Booking" di cloud)
        database = FirebaseDatabase.getInstance().getReference("Booking")

        val layananDipilih = intent.getStringExtra("NAMA_LAYANAN")

        binding.btnReset.setOnClickListener {
            binding.edtNama.text?.clear()
            binding.edtNomor.text?.clear()
            binding.edtMotor.text?.clear()
            binding.edtKeluhan.text?.clear()
            binding.rgLayanan.clearCheck()
        }

        binding.btnSimpan.setOnClickListener {
            val nama = binding.edtNama.text.toString()
            val nomor = binding.edtNomor.text.toString()
            val motor = binding.edtMotor.text.toString()
            val keluhan = binding.edtKeluhan.text.toString()

            val selectedId = binding.rgLayanan.checkedRadioButtonId
            val layanan = if (selectedId != -1) {
                findViewById<RadioButton>(selectedId).text.toString()
            } else {
                layananDipilih ?: "Tidak dipilih"
            }

            if (nama.isEmpty() || nomor.isEmpty()) {
                Toast.makeText(this, "Nama dan Nomor wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // --- PROSES SIMPAN KE FIREBASE ---

            // A. Buat ID unik (acak) untuk setiap booking
            val bookingId = database.push().key

            // B. Masukkan data ke dalam model BookingData
            val bookingData = BookingData(bookingId, nama, nomor, motor, layanan, keluhan)

            // C. Kirim ke Firebase
            if (bookingId != null) {
                database.child(bookingId).setValue(bookingData).addOnSuccessListener {

                    // Jika Berhasil Simpan ke Cloud, baru pindah halaman
                    Toast.makeText(this, "Data Berhasil Disimpan ke Cloud!", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, ResultActivity::class.java)
                    intent.putExtra("NAMA", nama)
                    intent.putExtra("NOMOR", nomor)
                    intent.putExtra("MOTOR", motor)
                    intent.putExtra("LAYANAN", layanan)
                    intent.putExtra("KELUHAN", keluhan)
                    startActivity(intent)
                    finish()

                }.addOnFailureListener {
                    // Jika Gagal (misal internet mati)
                    Toast.makeText(this, "Gagal menyimpan: ${it.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}