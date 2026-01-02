package com.PROYEK.proyekpmob

// Class ini khusus untuk membungkus data yang mau dikirim ke Firebase
data class BookingData(
    val id: String? = null,
    val nama: String? = null,
    val nomorHP: String? = null,
    val jenisMotor: String? = null,
    val layanan: String? = null,
    val keluhan: String? = null
)