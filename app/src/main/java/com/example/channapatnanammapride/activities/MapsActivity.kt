package com.example.channapatnanammapride.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.firebase.DemoData
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maps)
        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        DemoData.artisans.forEach { artisan ->
            map.addMarker(
                MarkerOptions()
                    .position(LatLng(artisan.latitude, artisan.longitude))
                    .title(artisan.workshop)
                    .snippet("${artisan.name}, ${artisan.location}")
            )
        }
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(12.6525, 77.2075), 14f))
    }
}
