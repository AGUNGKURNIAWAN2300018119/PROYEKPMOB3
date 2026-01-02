package com.PROYEK.proyekpmob

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class LayananBengkel(
    val nama: String,
    val deskripsi: String,
    val harga: String,
    val photo: Int
) : Parcelable
