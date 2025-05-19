//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1.softwareconstruction.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.FireStoreSubject;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Observer;
import com.google.firebase.auth.FirebaseAuth;

import java.util.Objects;

public class UserPageActivity extends AppCompatActivity implements Observer {

    private Button logoutButton;
    private FirebaseAuth mAuth;

    @Override
    public void become() {
        FireStoreSubject.getInstance().addObserver(this);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        become();

        mAuth = FirebaseAuth.getInstance();

        // Set user name
        TextView textView = findViewById(R.id.user_name);
        textView.setText(LoginActivity.userName);

        Toolbar toolbar = findViewById(R.id.toolbar_of_usericon);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        Button buttonToDataPage = findViewById(R.id.dataPage);
        buttonToDataPage.setOnClickListener(v -> {
            Intent intent = new Intent(UserPageActivity.this, DataPageActivity.class);
            startActivity(intent);
        });

        logoutButton = findViewById(R.id.logoutButton);
        logoutButton.setOnClickListener(v -> {
            FireStoreSubject.getInstance().removeAll();
            mAuth.signOut(); // Sign out the Firebase user
            Intent intent = new Intent(UserPageActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            FireStoreSubject.getInstance().remove(this);

            finish(); // Close the current activity when the top-left back button is clicked
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}