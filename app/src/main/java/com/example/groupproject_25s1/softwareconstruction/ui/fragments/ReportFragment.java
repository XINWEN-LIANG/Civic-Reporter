//@author: Zihan Tang (u7897224)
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
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.FireStoreSubject;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Observer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Parser;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Word;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.Problem;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.ProblemFactory;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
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
public class ReportFragment extends Fragment  {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    public static  HashMap<String, Integer> order = new HashMap<>();


    private LatLng latLngInReport = MapFragment.latLng;

    private BottomNavigationView bottomNavigationView;


    public static FirebaseFirestore dataBase = FirebaseFirestore.getInstance();





    public ReportFragment() {}


    public void changeValue(Word word){

        if (word.getWord() != null) {
            for (Map.Entry<String, Integer> group : order.entrySet()) {
                int value = group.getValue();
                if (group.getKey().toLowerCase().contains(word.getString().toLowerCase())) {
                    group.setValue(value + 1);
                }
            }
            changeValue(word.getWord());
        }

        else {
            for (Map.Entry<String, Integer> group : order.entrySet()) {
                int value = group.getValue();
                if (group.getKey().toLowerCase().contains(word.getString().toLowerCase())) {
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



        String[] standard = {"damage problem with alphabetical ascending order", "damage problem with alphabetical descending order"};


        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_report, container, false);
        bottomNavigationView = requireActivity().findViewById(R.id.bottom_navigation);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(requireContext(), android.R.layout.simple_list_item_1,  new ArrayList<>(Arrays.asList(address)));
        ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(requireContext(), android.R.layout.simple_list_item_1,  new ArrayList<>(Arrays.asList(standard)));


        TextView location = (TextView) view.findViewById(R.id.location);
        location.setText(MapFragment.locationNow);


        Button searchButton = (Button) view.findViewById(R.id.search_button);
        EditText editText = (EditText) view.findViewById(R.id.search_badge);

        AutoCompleteTextView filter =(AutoCompleteTextView) view.findViewById(R.id.search_badge2);
        Button buttonForFilter = (Button) view.findViewById(R.id.search_button2);
        Button clear = (Button) view.findViewById(R.id.search_button3);
        filter.setOnClickListener(v -> filter.showDropDown());
        filter.setAdapter(adapter2);
        filter.setKeyListener(null);


        filter.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String inTheList = adapter2.getItem(position);
                filter.setText(inTheList);
            }
        });

        buttonForFilter.setOnClickListener(v -> {
            ArrayList<String> filterResult = new ArrayList<>();



            if (location.getText().toString().isEmpty()) {
                Toast.makeText(requireContext(), "You need to select location first", Toast.LENGTH_SHORT).show();
            }
            else if (filter.getText().toString().contains("damage") && filter.getText().toString().contains("descending")){
                for (String s : address) {
                    if (s.contains("damage")) {
                        filterResult.add(s);
                    }
                }
                address = filterResult.toArray(new String[0]);
                filterResult.sort(Comparator.reverseOrder());
                adapter.clear();
                adapter.addAll(filterResult);
                adapter.notifyDataSetChanged();
            }
            else if (filter.getText().toString().contains("damage") && filter.getText().toString().contains("ascending")){
                for (String s : address) {
                    if (s.contains("damage")) {
                        filterResult.add(s);
                    }
                }
                address = filterResult.toArray(new String[0]);
                Collections.sort(filterResult);
                adapter.clear();
                adapter.addAll(filterResult);
                adapter.notifyDataSetChanged();
            }else {
                Toast.makeText(requireContext(), "You should add standard", Toast.LENGTH_SHORT).show();
            }

        });

        clear.setOnClickListener(v -> {

            editText.setText("");
            filter.setText("");


            String[] addressOriginal={"Submit lamp broken","Submit road problem","Submit fitness equipment damage",
                    "Submit barrier-free facilities damage","Submit public drinking water points damage",
                    "Submit fire-fighting facilities","Submit telephone booth damage",
                    "Submit pedestrian paths occupied","Submit public green space damage",
                    "Submit drainage system blocked","Submit elevator failure","Submit sign damage","Submit bus station damage",
                    "Submit animal waste not cleaned up","Submit public surveillance damage","Submit emergency button damage",
                    "Submit vegetation need pruning","Submit water pollution","Submit sidewalk damage",
                    "Submit public wifi damage","Submit heating damage","Submit electricity support damage","Submit handrail damage",
                    "Submit traffic light damage", "Submit littering","Submit public toilet problem","Submit urban noise",
                    "Submit disable equipment damage"};
            List<String> listOriginal = new ArrayList<>(Arrays.asList(addressOriginal));
            adapter.clear();
            adapter.addAll(listOriginal);
            adapter.notifyDataSetChanged();

        });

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
                    Problem problem = ProblemFactory.creatProblem(inTheList);
                    ProblemProgress problemProgress = problem.ceartProblemProgress();
                    TrackFragment.listOfProblem.add(problemProgress);
                    if (inTheList!=null) {
                        problemToSolved = inTheList.substring(7);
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





