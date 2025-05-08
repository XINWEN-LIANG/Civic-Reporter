package com.example.groupproject_25s1.softwareconstruction.ui.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ReportFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ReportFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private LatLng latLngInReport = MapFragment.latLng;

    private BottomNavigationView bottomNavigationView;


    public static FirebaseFirestore dataBase = FirebaseFirestore.getInstance();



    public ReportFragment() {
        // Required empty public constructor
    }

    public String[] address={"Submit Lampbroken"," Submit roadproblem","Submit fitness equipment damage",
            "Submit barrier-free facilities damage","Submit public drinking water points damage",
            "Submit fire-fighting facilities","Submit telephone booth damage",
            "Submit pedestrian paths occupied","Submit public green space damage",
            "Submit drainage system blocked","Submit elevator failure","Submit sign damage","Submit bus station damage"};




    public String getCurrentTime() {
        SimpleDateFormat timeOfSubmitting = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return timeOfSubmitting.format(new Date());
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ReportFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ReportFragment newInstance(String param1, String param2) {
        ReportFragment fragment = new ReportFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_report, container, false);
        bottomNavigationView = requireActivity().findViewById(R.id.bottom_navigation);


        ArrayAdapter<String> adapter = new ArrayAdapter<String>(requireContext(), android.R.layout.simple_list_item_1, address);
        ListView listView = (ListView) view.findViewById(R.id.list_view_problem1);
        listView.setAdapter(adapter);


        TextView location = (TextView) view.findViewById(R.id.location);
        location.setText(MapFragment.locationNow);



        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Fragment selectedFragment = new TrackFragment();
                String title = "Track";
                requireActivity().setTitle(title);
                requireActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();


               Marker marker = MapFragment.map.addMarker(new MarkerOptions()
                        .position(latLngInReport)
                        .title("Problem")
                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));


               LatLng latLngToAdd = latLngInReport;

               MapFragment.listOfBlueMarkerLatin.add(latLngToAdd);


                String problemToSolved = "problem";
                String timeToSolved = getCurrentTime();
                String locationToSolved = MapFragment.locationNow;









                switch (position){
                    case 0:
                        ProblemProgress lampbroke = new ProblemProgress("lampbroken", R.drawable.lamp);
                        TrackFragment.listOfProblem.add(lampbroke);
                        problemToSolved = "Lamp Broken";

                        break;
                    case 1:
                        ProblemProgress roadbroke = new ProblemProgress("roadbroken", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(roadbroke);
                        problemToSolved = "Road Broken";
                        break;
                }
                bottomNavigationView.setSelectedItemId(R.id.nav_track);

                Map<String, String> dataToSaved = new HashMap<>();
                dataToSaved.put("Time", timeToSolved);
                dataToSaved.put("Location", locationToSolved);
                dataToSaved.put("Problem", problemToSolved);


                dataBase.collection("dataToSaved").add(dataToSaved);


                dataBase.collection("dataToSaved")
                        .get()
                        .addOnSuccessListener(querySnapshot -> {
                            for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                                Log.d("FirebaseData", document.getData().toString());
                            }
                        });




                Toast.makeText(requireContext(), "You submit successfully", Toast.LENGTH_SHORT).show();
            }
        });
        return view;
    }





}