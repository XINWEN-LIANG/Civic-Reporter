//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1.softwareconstruction.ui.fragments;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.SearchDataResultActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.FireStoreSubject;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.Observer;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MapFragment extends Fragment implements OnMapReadyCallback {

    public static GoogleMap.OnInfoWindowClickListener infoWindowClickListener;

    public static GoogleMap map;
    public static Marker currentMarker;

    public static List<LatLng> listOfBlueMarkerLatin = new ArrayList<>();

    public static List<LatLng> listOfLatinToRecord = new ArrayList<>();

    public static LatLng latLng;
    public static List<String> listOfLocationOfPlace = new ArrayList<>();


    public static String locationNow;


    private BottomNavigationView bottomNavigationView;

    public MapFragment() {}



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_map, container, false);

        bottomNavigationView = requireActivity().findViewById(R.id.bottom_navigation);

        Button button = (Button) view.findViewById(R.id.show_button);
        button.setOnClickListener(v -> {
            if (SearchDataResultActivity.latLngOfProblem != null) {
                map.addMarker(new MarkerOptions()
                        .position(SearchDataResultActivity.latLngOfProblem)
                        .title(SearchDataResultActivity.problemName + " " + "is here")
                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));
            }else {
                Toast.makeText(getContext(), "You should choose a history problem.", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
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

        if ( !listOfBlueMarkerLatin.isEmpty()) {

            for(LatLng place : listOfBlueMarkerLatin)
           map.addMarker(new MarkerOptions()
                    .position(place)
                    .title("Problem")
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));
        }



        infoWindowClickListener = marker -> {
            if (marker.getTitle().equals("Selected Location")){
                latLng = marker.getPosition();

                listOfLatinToRecord.add(latLng);

                double latitude = marker.getPosition().latitude;
                double longitude = marker.getPosition().longitude;
                Fragment selectedFragment = new ReportFragment();
                String title = "Report";
                requireActivity().setTitle(title);
                requireActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
                bottomNavigationView.setSelectedItemId(R.id.nav_report);

                String locationOfPlace = "latitude: "+latitude+"   "+"longitude: "+longitude;
                locationNow = locationOfPlace;
                listOfLocationOfPlace.add(locationOfPlace);
            }

            else if (marker.getTitle().contains(" is here")){
                marker.remove();
            }

        };


        // click：add/update red marker
        map.setOnMapClickListener(latLng -> {
            if (currentMarker != null) currentMarker.remove();

            currentMarker = map.addMarker(new MarkerOptions()
                    .position(latLng)
                    .title("Selected Location")
                    .draggable(true));

        });

        map.setOnInfoWindowClickListener(infoWindowClickListener);



    }
}
