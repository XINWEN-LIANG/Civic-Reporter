package com.example.groupproject_25s1.softwareconstruction.ui;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.example.groupproject_25s1.R;


public class LoginActivity extends AppCompatActivity {

    private EditText emailEditText, passwordEditText;
    private Button loginButton;
    private ProgressBar loginProgressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);
        loginProgressBar = findViewById(R.id.loading);

        loginButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "email & password", Toast.LENGTH_SHORT).show();
                return;
            }

            loginProgressBar.setVisibility(View.VISIBLE);
            loginButton.setEnabled(false);

            //
            if (email.equals("user@example.com") && password.equals("123456")) {
                Toast.makeText(this, "login success", Toast.LENGTH_SHORT).show();
                navigateToHomepage();
            } else {
                Toast.makeText(this, "email/password wrong", Toast.LENGTH_SHORT).show();
            }

            loginProgressBar.setVisibility(View.GONE);
            loginButton.setEnabled(true);
        });
    }

    private void navigateToHomepage() {
        Intent intent = new Intent(LoginActivity.this, HomepageActivity.class);
        startActivity(intent);
        finish();
    }

}
