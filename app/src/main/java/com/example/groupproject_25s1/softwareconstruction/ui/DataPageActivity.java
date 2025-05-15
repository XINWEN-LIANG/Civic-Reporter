package com.example.groupproject_25s1.softwareconstruction.ui;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.groupproject_25s1.R;

import android.content.res.AssetManager;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.groupproject_25s1.softwareconstruction.ui.fragments.MapFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgressForData;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProgressAdapter;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProgressAdapterForData;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ReportFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.AVLTree;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.FireStoreSubject;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Observer;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DataPageActivity extends AppCompatActivity implements Observer {

       Context context = this;

       AVLTree searchTree = new AVLTree();

       public static List<DocumentSnapshot> searchSet = new ArrayList<>();

    @Override
    public void become() {
        FireStoreSubject.getInstance().addObserver(this);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_data_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        become();



        Toolbar toolbar = findViewById(R.id.toolbar_of_dataPage);
        setSupportActionBar(toolbar);

        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);




        AutoCompleteTextView selectProblem = (AutoCompleteTextView) findViewById(R.id.search_badge2);
        AutoCompleteTextView selectTime = (AutoCompleteTextView) findViewById(R.id.search_badge);
        Button searchButton = (Button) findViewById(R.id.search_button);
        Button clearButton = (Button) findViewById(R.id.clear_button);


        String[] timeForSelect = {"2025-04-29","2025-04-30","2025-05-01","2025-05-02",
                "2025-05-03", "2025-05-04","2025-05-05","2025-05-06","2025-05-07","2025-05-08","2025-05-09","2025-05-10","2025-05-11",
                "2025-05-12","2025-05-13","2025-05-14","2025-05-15","2025-05-16","2025-05-17","2025-05-18","2025-05-19","2025-05-20",
                "2025-05-21","2025-05-22","2025-05-23","2025-05-24","2025-05-25","2025-05-26","2025-05-27","2025-05-28","2025-05-29",
                "2025-05-30", "2025-05-31","2025-06-01","2025-06-02","2025-06-03","2025-06-04","2025-06-05","2025-06-06","2025-06-07",
                "2025-06-08","2025-06-09","2025-06-10","2025-06-11","2025-06-12","2025-06-13","2025-06-14","2025-06-15","2025-06-16",
                "2025-06-17","2025-06-18","2025-06-19","2025-06-20","2025-06-21","2025-06-22","2025-06-23","2025-06-24","2025-06-25",
                "2025-06-26","2025-06-27","2025-06-28","2025-06-29","2025-06-30","2025-07-01","2025-07-02","2025-07-03","2025-07-04",
                "2025-07-05","2025-07-06","2025-07-07","2025-07-08","2025-07-09","2025-07-10"};

         String[] type={"lamp broken","road broken","fitness equipment damage",
                "barrier-free facilities damage","public drinking water points damage",
                "fire-fighting facilities","telephone booth damage",
                "pedestrian paths occupied","public green space damage",
                "drainage system blocked","elevator failure","sign damage","bus station damage",
                 "animal waste not cleaned up","public surveillance damage","emergency button damage",
                 "vegetation need pruning","water pollution","sidewalk damage",
                 "public wifi damage","heating damage","electricity support damage","handrail damage",
                 "traffic light damage", "littering","public toilet problem","urban noise",
                 "disable equipment damage"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, timeForSelect);
        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, type);
        selectTime.setAdapter(adapter);
        selectProblem.setAdapter(adapter2);

        selectTime.setOnClickListener(v -> selectTime.showDropDown());
        selectTime.setKeyListener(null);
        selectProblem.setOnClickListener(v -> selectProblem.showDropDown());
        selectProblem.setKeyListener(null);
        selectTime.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String inTheList = adapter.getItem(position);
                selectTime.setText(inTheList);
            }
        });

        selectProblem.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String inTheList = adapter2.getItem(position);
                selectProblem.setText(inTheList);
            }
        });


        clearButton.setOnClickListener(v -> {
           selectTime.setText("");
           selectProblem.setText("");
        });


        searchButton.setOnClickListener(v -> {

            List<DocumentSnapshot> searchResult = new ArrayList<>();
            String inputTime = selectTime.getText().toString();
            String inputProblem = selectProblem.getText().toString();

            if (!(inputTime.isEmpty() || inputProblem.isEmpty())) {
                searchTree.find(inputTime, inputProblem, searchResult);
                searchSet = searchResult;
                if (searchSet.isEmpty()){
                    Toast.makeText(context, "We don't have this record", Toast.LENGTH_SHORT).show();
                }else {
                    Intent intent = new Intent(DataPageActivity.this, SearchDataResultActivity.class);
                    startActivity(intent);
                }
            }else {
                Toast.makeText(context, "Must select problem and time", Toast.LENGTH_SHORT).show();
            }

        });



        Task<QuerySnapshot> setOfData = ReportFragment.dataBase.collection("dataToSaved").orderBy("Time", Query.Direction.DESCENDING).get();
        setOfData.addOnSuccessListener(querySnapshot ->{
            for (DocumentSnapshot information : querySnapshot) {
                searchTree.insert(information);
            }

        });


        new CountDownTimer(10_000, 10_000) {
            public void onTick(long millisUntilFinished) {
                List<ProblemProgressForData> listOfProblemOfData = new ArrayList<>();
                Task<QuerySnapshot> setOfData = ReportFragment.dataBase.collection("dataToSaved").orderBy("Time", Query.Direction.DESCENDING).get();
                setOfData.addOnSuccessListener(setOfDatabase ->
                {
                    for (DocumentSnapshot information : setOfDatabase) {
                        String problemType2 = information.getString("Problem");
                        String problemType = problemType2.toLowerCase();
                        String time = information.getString("Time");
                        String location = information.getString("Location");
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
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.escalator_failure);
                            listOfProblemOfData.add(problem);
                        } else if (problemType.equals("sign damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.sign_damage);
                            listOfProblemOfData.add(problem);
                        } else if (problemType.equals("bus station damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.bus_station_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("animal waste not cleaned up")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.animal_waste_not_cleaned_up);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("public surveillance damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.public_surveillance_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("emergency button damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.emergency_button_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("vegetation need pruning")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.vegetation_need_pruning);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("water pollution")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.water_pollution);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("sidewalk damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.sidewalk_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("public wifi damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.public_wifi_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("heating damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.heating_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("electricity support damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.electricity_support_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("handrail damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.handrail_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("traffic light damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.traffic_light_damage);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("littering")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.literring);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("public toilet problem")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.public_toilet_problem);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("urban noise")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.urban_noise);
                            listOfProblemOfData.add(problem);
                        }else if (problemType.equals("disable equipment damage")) {
                            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.disable_equipment_damage);
                            listOfProblemOfData.add(problem);
                        }
                    }
                    ProgressAdapterForData progressAdapter = new ProgressAdapterForData(context, listOfProblemOfData);
                    ListView listView = (ListView) findViewById(R.id.list_view_problem3);
                    listView.setAdapter(progressAdapter);
                });
            }
            @Override
            public void onFinish() {
                start();
            }
        }.start();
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