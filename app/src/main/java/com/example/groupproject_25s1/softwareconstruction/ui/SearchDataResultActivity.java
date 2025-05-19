//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgressForData;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProgressAdapterForData;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.FireStoreSubject;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Observer;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.firestore.DocumentSnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SearchDataResultActivity extends AppCompatActivity implements Observer {

    Context context = this;

    public static LatLng latLngOfProblem;

    public static String problemName;

    public static String problemTime;


    @Override
    public void become() {
        FireStoreSubject.getInstance().addObserver(this);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_data_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        become();



        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_of_ResultPage);
        setSupportActionBar(toolbar);

        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        ListView listToShow = (ListView) findViewById(R.id.list_view_problem4);

        List<ProblemProgressForData> listOfProblemOfData = new ArrayList<>();

        for (DocumentSnapshot information : DataPageActivity.searchSet){
            String problemType1 = information.getString("Problem");
            String time = information.getString("Time");
            String location = information.getString("Location");
            String problemType = problemType1.toLowerCase();

            if (problemType.equals("lamp broken")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.lamp_broken);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("road broken")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.road_problem);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("fitness equipment damage")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.fitness_equipment_damage);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("barrier-free facilities damage")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.barrier_free_facilities_damage);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("public drinking water points damage")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.public_drinking_water_points_damage);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("pedestrian paths occupied")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.pedestrian_paths_occupied);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("public green space damage")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.public_green_space_damage);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("drainage system blocked")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.drainage_system_blocked);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("elevator failure")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.elevator_failure);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("sign damage")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.sign_damage);
                listOfProblemOfData.add(problem);
            } else if (problemType.equals("bus station damage")) {
                ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.bus_station_damage);
                listOfProblemOfData.add(problem);
            }

        }

        ProgressAdapterForData progressAdapter = new ProgressAdapterForData(context, listOfProblemOfData);

        listToShow.setAdapter(progressAdapter);

        listToShow.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                ProblemProgressForData dataNow = progressAdapter.getItem(position);

                if (dataNow != null) {


                    String problemType = dataNow.getSort();
                    String time = dataNow.getTime();
                    String locationToAdd = dataNow.getLocation();
                    String[] listToChoose = locationToAdd.split("\\s+");
                    String latitudeString = listToChoose[1];
                    if (latitudeString.contains(",")){
                        latitudeString = latitudeString.substring(0,latitudeString.length()-1);
                    }
                    String longitudeString = listToChoose[3];
                    double latitude = Double.parseDouble(latitudeString);
                    double longitude = Double.parseDouble(longitudeString);
                    LatLng latLngClick = new LatLng(latitude,longitude);
                    latLngOfProblem = latLngClick;
                    problemName = problemType;
                    problemTime = time;
                }
            }

        });
    }



    public boolean onOptionsItemSelected(@NonNull MenuItem item) {


        if (item.getItemId() == android.R.id.home){
            FireStoreSubject.getInstance().remove(this);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }



}