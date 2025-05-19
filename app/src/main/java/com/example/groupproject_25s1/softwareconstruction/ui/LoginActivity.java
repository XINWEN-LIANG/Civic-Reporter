//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1.softwareconstruction.ui;


import com.example.groupproject_25s1.softwareconstruction.ui.logic.LoginManager;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.UserSessionManager;
import com.example.groupproject_25s1.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.AuthResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.example.groupproject_25s1.softwareconstruction.ui.observers.ReportStatusManager;
import com.example.groupproject_25s1.softwareconstruction.ui.observers.ReportStatusObserver;
import com.example.groupproject_25s1.softwareconstruction.ui.observers.TrackListObserver;
import com.example.groupproject_25s1.softwareconstruction.ui.observers.NotificationObserver;

import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.NonNull;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;


public class LoginActivity extends AppCompatActivity {

    public static String userPassword;
    private EditText emailEditText, passwordEditText;
    private Button loginButton;
    private ProgressBar loginProgressBar;
    private TextView registerTextView;
    // Singleton pattern to manage login status
    private UserSessionManager sessionManager;

    public static String userName;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ReportStatusManager manager = ReportStatusManager.getInstance(this);
        manager.addObserver(new NotificationObserver(this));


        setContentView(R.layout.activity_login);

        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);
        loginProgressBar = findViewById(R.id.loading);
        registerTextView = findViewById(R.id.registerTextView);
        sessionManager = UserSessionManager.getInstance(this);
        loginButton.setEnabled(false);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();
                loginButton.setEnabled(!email.isEmpty() && !password.isEmpty());
            }

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        };

        emailEditText.addTextChangedListener(textWatcher);
        passwordEditText.addTextChangedListener(textWatcher);

        loginButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Email & password cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!LoginManager.isValidEmail(email)) {
                Toast.makeText(this, "Invalid email format", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!LoginManager.isValidPassword(password)) {
                Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show();
                return;
            }



            loginProgressBar.setVisibility(View.VISIBLE);
            loginButton.setEnabled(false);

            FirebaseAuth mAuth = FirebaseAuth.getInstance();
            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        loginProgressBar.setVisibility(View.GONE);
                        loginButton.setEnabled(true);

                        if (task.isSuccessful()) {
                            // UserSessionManager: keep login status
                            sessionManager.login(email, password);
                            Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();
                            userName = emailEditText.getText().toString().trim();
                            navigateToHomepage();
                        } else {
                            Toast.makeText(this, "Incorrect email or password", Toast.LENGTH_SHORT).show();
                            Log.e("Login", "Login failed", task.getException());
                        }
                    });
        });

        // Set OnClickListener for the register TextView
        registerTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create Intent to start RegisterActivity
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent); // Start RegisterActivity
            }
        });
    }

    public void navigateToHomepage() {
        Intent intent = new Intent(LoginActivity.this, HomepageActivity.class);
        startActivity(intent);
        finish();
    }
}