package com.example.googlemapapp;

import androidx.fragment.app.FragmentActivity;

import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;

public class MainActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);
    }

    // Map Ready
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Set Satellite View
        mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);

        // Click Listener
        mMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
            @Override
            public void onMapClick(LatLng latLng) {

                double lat = latLng.latitude;
                double lng = latLng.longitude;

                Toast.makeText(MainActivity.this,
                        "Latitude: " + lat + "\nLongitude: " + lng,
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}