package com.PROYEK.proyekpmob

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maps)

        // Menyiapkan Fragment Peta
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    // Dipanggil saat peta siap digunakan
    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // 1. Lokasi Bengkel Pusat ( Monas Jakarta)
        val bengkelPusat = LatLng(-6.175392, 106.827153)
        mMap.addMarker(MarkerOptions().position(bengkelPusat).title("Bengkel Pro Pusat"))

        // 2. Lokasi Cabang ( Bundaran HI)
        val bengkelCabang = LatLng(-6.194957, 106.823021)
        mMap.addMarker(MarkerOptions().position(bengkelCabang).title("Bengkel Pro Cabang Selatan"))

        // Arahkan kamera ke Bengkel Pusat dengan Zoom 15x
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(bengkelPusat, 15f))
    }
}