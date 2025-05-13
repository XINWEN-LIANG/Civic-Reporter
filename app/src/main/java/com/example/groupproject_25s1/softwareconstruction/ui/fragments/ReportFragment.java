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
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Parser;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Word;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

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

    public static  HashMap<String, Integer> order = new HashMap<>();


    private LatLng latLngInReport = MapFragment.latLng;

    private BottomNavigationView bottomNavigationView;


    public static FirebaseFirestore dataBase = FirebaseFirestore.getInstance();



    public ReportFragment() {
        // Required empty public constructor
    }


    public void changeValue(Word word){

    if (word.getWord() != null) {
        for (Map.Entry<String, Integer> group : order.entrySet()) {
            int value = group.getValue();
            if (group.getKey().contains(word.getString())) {
                group.setValue(value + 1);
            }
        }
        changeValue(word.getWord());
    }

    else {
        for (Map.Entry<String, Integer> group : order.entrySet()) {
            int value = group.getValue();
            if (group.getKey().contains(word.getString())) {
                group.setValue(value + 1);
            }
        }
      }
    }

    public String bestString(HashMap<String, Integer> map){
       int best = 0;
       String bestString = "";
        for (Map.Entry<String, Integer> group : map.entrySet()) {

                int value = group.getValue();
                if (value>= best) {
                    best = value;
                    bestString = group.getKey();
                }

        }
        return bestString;


    }




    public String[] address={"Submit lamp broken","Submit road problem","Submit fitness equipment damage",
            "Submit barrier-free facilities damage","Submit public drinking water points damage",
            "Submit fire-fighting facilities","Submit telephone booth damage",
            "Submit pedestrian paths occupied","Submit public green space damage",
            "Submit drainage system blocked","Submit elevator failure","Submit sign damage","Submit bus station damage",
            "Submit animal waste not cleaned up","Submit public surveillance damage","Submit emergency button damage",
            "Submit vegetation need pruning","Submit water pollution","Submit sidewalk damage",
            "Submit public wifi damage","Submit heating damage","Submit electricity support damage","Submit handrail damage",
            "Submit traffic light damage", "Submit littering","Submit public toilet problem","Submit urban noise",
            "Submit disable equipment damage"};


    public void setTheOrder(){

        for (String s : address) {
            order.put(s, 0);
        }

    }




    public void reSetOrder(){

        for(Map.Entry<String, Integer> group : order.entrySet()){
            group.setValue(0);
        }

    }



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

        setTheOrder();

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_report, container, false);
        bottomNavigationView = requireActivity().findViewById(R.id.bottom_navigation);



        Button searchButton = (Button) view.findViewById(R.id.search_button);
        EditText editText = (EditText) view.findViewById(R.id.search_badge);


        ArrayAdapter<String> adapter = new ArrayAdapter<String>(requireContext(), android.R.layout.simple_list_item_1,  new ArrayList<>(Arrays.asList(address)));
        ListView listView = (ListView) view.findViewById(R.id.list_view_problem1);
        listView.setAdapter(adapter);

        searchButton.setOnClickListener(v -> {

         String inputIntent = editText.getText().toString();
            Tokenizer tokenizer = new Tokenizer(getContext(),inputIntent);
            Parser parserOfInput = new Parser(tokenizer);
            Word result = parserOfInput.parseWord();
            if (result != null) {
                changeValue(result);
                HashMap<String, Integer> use = new HashMap<>(order);
                List<String> saveThing = new ArrayList<>();
                List<String> saveThing2 = new ArrayList<>();
                for (Map.Entry<String, Integer> group : use.entrySet()) {
                    if (group.getValue() == 0){
                        saveThing2.add(group.getKey());
                    }
                }
                for (String useless : saveThing2){
                    use.remove(useless);
                }

                while (!use.isEmpty()) {
                    String addToList = bestString(use);
                    saveThing.add(addToList);
                    if (!addToList.equals("")) {
                        use.remove(addToList);
                    }
                }
                address = saveThing.toArray(new String[0]);

               adapter.clear();
               adapter.addAll(saveThing);
               adapter.notifyDataSetChanged();

                reSetOrder();


            }else {
                Toast.makeText(getContext(), "there is not this type.", Toast.LENGTH_SHORT).show();
            }
        });





        TextView location = (TextView) view.findViewById(R.id.location);
        location.setText(MapFragment.locationNow);



        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                if (location.getText().toString().isEmpty()) {
                    Toast.makeText(requireContext(), "You need to select location first", Toast.LENGTH_SHORT).show();
                }
                else {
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


                    String inTheList = adapter.getItem(position);


                    switch (Objects.requireNonNull(inTheList)) {
                        case "Submit lamp broken": {
                            ProblemProgress problem = new ProblemProgress("lampbroken", R.drawable.lamp_broken);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "lamp broken";
                            break;
                        }
                        case "Submit road problem": {
                            ProblemProgress problem = new ProblemProgress("roadbroken", R.drawable.road_problem);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "road broken";
                            break;
                        }
                        case "Submit fitness equipment damage": {
                            ProblemProgress problem = new ProblemProgress("fitness equipment damage", R.drawable.fitness_equipment_damage);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "fitness equipment damage";
                            break;
                        }
                        case "Submit barrier-free facilities damage": {
                            ProblemProgress problem = new ProblemProgress("barrier-free facilities damage", R.drawable.barrier_free_facilities_damage);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "barrier-free facilities damage";
                            break;
                        }
                        case "Submit public drinking water points damage": {
                            ProblemProgress problem = new ProblemProgress("public drinking water points damage", R.drawable.public_drinking_water_points_damage);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "public drinking water points damage";
                            break;
                        }
                        case "Submit fire-fighting facilities": {
                            ProblemProgress problem = new ProblemProgress("fire-fighting facilities", R.drawable.fire_fighting_facilities);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "fire-fighting facilities";
                            break;
                        }
                        case "Submit telephone booth damage": {
                            ProblemProgress problem = new ProblemProgress("telephone booth damage", R.drawable.telephone_booth_damage);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "telephone booth damage";
                            break;
                        }
                        case "Submit pedestrian paths occupied": {
                            ProblemProgress problem = new ProblemProgress("pedestrian paths occupied", R.drawable.pedestrian_paths_occupied);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "pedestrian paths occupied";
                            break;
                        }
                        case "Submit drainage system blocked": {
                            ProblemProgress problem = new ProblemProgress("drainage system blocked", R.drawable.drainage_system_blocked);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "drainage system blocked";
                            break;
                        }
                        case "Submit public green space damage": {
                            ProblemProgress problem = new ProblemProgress("public green space damage", R.drawable.public_green_space_damage);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "public green space damage";
                            break;
                        }
                        case "Submit elevator failure": {
                            ProblemProgress problem = new ProblemProgress("elevator failure", R.drawable.escalator_failure);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "elevator failure";
                            break;
                        }
                        case "Submit bus station damage": {
                            ProblemProgress problem = new ProblemProgress("bus station damage", R.drawable.bus_station_damage);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "bus station damage";
                            break;
                        }




                        case "Submit littering": {
                            ProblemProgress problem = new ProblemProgress("littering", R.drawable.literring);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "littering";
                            break;
                        }


                        case "Submit public toilet problem": {
                            ProblemProgress problem = new ProblemProgress("public toilet problem", R.drawable.public_toilet_problem);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "public toilet problem";
                            break;
                        }

                        case "Submit urban noise": {
                            ProblemProgress problem = new ProblemProgress("urban noise", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "urban noise";
                            break;
                        }

                        case "Submit disable equipment damage": {
                            ProblemProgress problem = new ProblemProgress("disable equipment damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "disable equipment damage";
                            break;
                        }

                        case "Submit heating damage": {
                            ProblemProgress problem = new ProblemProgress("heating damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "heating damage";
                            break;
                        }

                        case "Submit electricity support damage": {
                            ProblemProgress problem = new ProblemProgress("electricity support damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "electricity support damage";
                            break;
                        }

                        case "Submit handrail damage": {
                            ProblemProgress problem = new ProblemProgress("handrail damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "handrail damage";
                            break;
                        }

                        case "Submit traffic light damage": {
                            ProblemProgress problem = new ProblemProgress("traffic light damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "traffic light damage";
                            break;
                        }


                        case "Submit animal waste not cleaned up": {
                            ProblemProgress problem = new ProblemProgress("animal waste not cleaned up", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "animal waste not cleaned up";
                            break;
                        }


                        case "Submit public surveillance damage": {
                            ProblemProgress problem = new ProblemProgress("public surveillance damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "public surveillance damage";
                            break;
                        }


                        case "Submit emergency button damage": {
                            ProblemProgress problem = new ProblemProgress("emergency button damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "emergency button damage";
                            break;
                        }


                        case "Submit vegetation need pruning": {
                            ProblemProgress problem = new ProblemProgress("vegetation need pruning", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "vegetation need pruning";
                            break;
                        }


                        case "Submit water pollution": {
                            ProblemProgress problem = new ProblemProgress("water pollution", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "water pollution";
                            break;
                        }

                        case "Submit sidewalk damage": {
                            ProblemProgress problem = new ProblemProgress("sidewalk damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "sidewalk damage";
                            break;
                        }


                        case "Submit public wifi damage": {
                            ProblemProgress problem = new ProblemProgress("public wifi damage", R.drawable.urban_noise);
                            TrackFragment.listOfProblem.add(problem);
                            problemToSolved = "public wifi damage";
                            break;
                        }








                    }


                    bottomNavigationView.setSelectedItemId(R.id.nav_track);

                    Map<String, String> dataToSaved = new HashMap<>();
                    dataToSaved.put("Time", timeToSolved);
                    dataToSaved.put("Location", locationToSolved);
                    dataToSaved.put("Problem", problemToSolved);


                    dataBase.collection("dataToSaved").add(dataToSaved);





                    Toast.makeText(requireContext(), "You submit successfully", Toast.LENGTH_SHORT).show();
                }
                MapFragment.locationNow = "";
            }
        });
        return view;
    }





}