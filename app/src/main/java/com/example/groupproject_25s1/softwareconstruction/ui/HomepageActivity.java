package com.example.groupproject_25s1.softwareconstruction.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.MapFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ReportFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.TrackFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.FireStoreSubject;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Observer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Subject;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;


import java.util.Objects;


public class HomepageActivity extends AppCompatActivity implements Observer {

    private BottomNavigationView bottomNav;

    public Context context = this;




    @Override
    public void become() {
        FireStoreSubject.getInstance().addObserver(this);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_homepage);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        become();

        Toolbar toolbar = findViewById(R.id.toolbar_of_usericon);
        setSupportActionBar(toolbar);

        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);



        new CountDownTimer(10_00, 10_00) {
            public void onTick(long millisUntilFinished) {
                if ( FireStoreSubject.getInstance().isChange()){
                    if (!FireStoreSubject.listOfUIObserver.isEmpty()) {
                        FireStoreSubject.getInstance().sendMessage(FireStoreSubject.listOfUIObserver.get(FireStoreSubject.listOfUIObserver.size() - 1));
                    }
                }
            }
            @Override
            public void onFinish() {
                start();
            }
        }.start();





        bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment;

            int itemId = item.getItemId();

            if (itemId == R.id.nav_report) {
                selectedFragment = new ReportFragment();
                toolbar.setTitle("Report");
            } else if (itemId == R.id.nav_track) {
                selectedFragment = new TrackFragment();
                toolbar.setTitle("Track");
            } else {
                selectedFragment = new MapFragment();
                toolbar.setTitle("Home");
            }



            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, selectedFragment)
                    .commit();

            return true;
        });


        // 默认选中地图图标并加载地图 Fragment
        bottomNav.setSelectedItemId(R.id.nav_map);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.user_icon, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_user) {
            Intent intent = new Intent(HomepageActivity.this, UserPageActivity.class);
            startActivity(intent);
            return true;
        }

        if (item.getItemId() == android.R.id.home){
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }






}