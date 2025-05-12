package com.example.groupproject_25s1.softwareconstruction.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.ProblemChoose;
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


        bottomNavigationView = requireActivity().findViewById(R.id.bottom_navigation);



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

        if ( !listOfBlueMarkerLatin.isEmpty()) {

            for(LatLng place : listOfBlueMarkerLatin)
           map.addMarker(new MarkerOptions()
                    .position(place)
                    .title("Problem")
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));
        }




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
            try {
                if (marker.getTitle().equals("Selected Location")){
                    // 先设置位置变量
                    latLng = marker.getPosition();
                    double latitude = marker.getPosition().latitude;
                    double longitude = marker.getPosition().longitude;
                    String locationOfPlace = "latitude: "+latitude+"   "+"longtitude: "+longitude;
                    locationNow = locationOfPlace;
                    listOfLatinToRecord.add(latLng);
                    listOfLocationOfPlace.add(locationOfPlace);

                    // 记录日志
                    Log.d("MapFragment", "设置位置: " + latLng);
                    Log.d("MapFragment", "设置地址: " + locationNow);

                    // 然后再导航
                    Fragment selectedFragment = new ReportFragment();
                    String title = "Report";
                    requireActivity().setTitle(title);
                    requireActivity().getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, selectedFragment)
                            .commit();
                    bottomNavigationView.setSelectedItemId(R.id.nav_report);
                }
            } catch (Exception e) {
                Log.e("MapFragment", "点击信息窗口时出错", e);
                Toast.makeText(requireContext(), "选择位置时出错: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });



    }
}
