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
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;


import com.example.groupproject_25s1.softwareconstruction.ui.fragments.MapFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgressForData;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProgressAdapter;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProgressAdapterForData;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ReportFragment;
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

public class DataPageActivity extends AppCompatActivity {

       Context context = this;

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
        Toolbar toolbar = findViewById(R.id.toolbar_of_dataPage);
        setSupportActionBar(toolbar);

        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);


        new CountDownTimer(10_000, 10_000) {
            public void onTick(long millisUntilFinished) {
                List<ProblemProgressForData> listOfProblemOfData = new ArrayList<>();
                Task<QuerySnapshot> setOfData = ReportFragment.dataBase.collection("dataToSaved").orderBy("Time", Query.Direction.DESCENDING).get();
                setOfData.addOnSuccessListener(querySnapshot ->

                {

                    for (DocumentSnapshot information : querySnapshot) {
                        String problemType = information.getString("Problem");
                        String time = information.getString("Time");
                        String location = information.getString("Location");
                        ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.roadproblem);
                        listOfProblemOfData.add(problem);
                    }


                    ProgressAdapterForData progressAdapter = new ProgressAdapterForData(context, listOfProblemOfData);
                    ListView listView = (ListView) findViewById(R.id.list_view_problem3);
                    listView.setAdapter(progressAdapter);
                });

            }
            public void onFinish() {
              start();
            }
        }.start();
    }


    public boolean onOptionsItemSelected(@NonNull MenuItem item) {


        if (item.getItemId() == android.R.id.home){
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


}