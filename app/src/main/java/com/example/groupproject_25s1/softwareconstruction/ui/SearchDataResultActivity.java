package com.example.groupproject_25s1.softwareconstruction.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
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
import com.google.firebase.firestore.DocumentSnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SearchDataResultActivity extends AppCompatActivity {

    Context context = this;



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

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_of_ResultPage);
        setSupportActionBar(toolbar);

        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        ListView listToShow = (ListView) findViewById(R.id.list_view_problem4);

        List<ProblemProgressForData> listOfProblemOfData = new ArrayList<>();

        for (DocumentSnapshot information : DataPageActivity.searchTime){
            String problemType = information.getString("Problem");
            String time = information.getString("Time");
            String location = information.getString("Location");
            ProblemProgressForData problem = new ProblemProgressForData(problemType, time, location, R.drawable.roadproblem);
            listOfProblemOfData.add(problem);

        }

        ProgressAdapterForData progressAdapter = new ProgressAdapterForData(context, listOfProblemOfData);

        listToShow.setAdapter(progressAdapter);

    }





    public boolean onOptionsItemSelected(@NonNull MenuItem item) {


        if (item.getItemId() == android.R.id.home){
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }



}