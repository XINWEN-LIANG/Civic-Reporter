package com.example.groupproject_25s1.softwareconstruction.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.ProblemChoose;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapFragment extends Fragment implements OnMapReadyCallback {

    private GoogleMap map;
    private Marker currentMarker;

    public MapFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {



        return inflater.inflate(R.layout.fragment_map, container, false);



    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        SupportMapFragment mapFragment =
                (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        map = googleMap;

        // location：Canberra
        LatLng canberra = new LatLng(-35.2809, 149.1300);
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(canberra, 14));

        // click：add/update red marker
        map.setOnMapClickListener(latLng -> {
            if (currentMarker != null) currentMarker.remove();

            currentMarker = map.addMarker(new MarkerOptions()
                    .position(latLng)
                    .title("Selected Location")
                    .draggable(true));

            // TODO：add selected location to Activity，such as：
            // ((HomepageActivity)getActivity()).setSelectedLocation(latLng);
        });

        map.setOnInfoWindowClickListener(marker -> {
            if (marker.getTitle().equals("Selected Location")){

                double latitude = marker.getPosition().latitude;
                double longitude = marker.getPosition().longitude;
                Intent turn = new Intent(getActivity(), ProblemChoose.class);
                turn.putExtra("latitude", marker.getPosition().latitude);
                turn.putExtra("longitude", marker.getPosition().longitude);
                startActivity(turn);
            }
        });



    }
}
