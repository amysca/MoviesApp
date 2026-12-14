package com.example.livrable2.Vue;

import androidx.annotation.NonNull;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapActivity extends SupportMapFragment implements OnMapReadyCallback {

    private GoogleMap googleMap;

    public MapActivity() {
        getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {

        this.googleMap = googleMap;
        //Setter les coordonnées GPS de notre college
        LatLng Developpeuse = new LatLng(46.810339, -71.219795);
        //Ajouter un marqueur textuel
        this.googleMap.addMarker(new MarkerOptions().position(Developpeuse).title("Développeuse de l'application"));
        //Déplacer la caméra vers notre emplacement
        this.googleMap.moveCamera(CameraUpdateFactory.newLatLng(Developpeuse));
        this.googleMap.setMinZoomPreference(14);
        this.googleMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
            @Override
            public void onMapClick(LatLng latLng) {
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(latLng);
                markerOptions.title(latLng.latitude + " : " + latLng.longitude);
                googleMap.clear();
                googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 10));
            }
        });
    }
}
