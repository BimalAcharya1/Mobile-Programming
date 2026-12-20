package com.example.lab1;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Choose the layout requested from the main menu
        String type = getIntent().getStringExtra(MainActivity.EXTRA_LAYOUT);
        if (MainActivity.LAYOUT_ABSOLUTE.equals(type)) {
            setContentView(R.layout.activity_login_absolute);
        } else if (MainActivity.LAYOUT_CONSTRAINT.equals(type)) {
            setContentView(R.layout.activity_login_constraint);
        } else {
            setContentView(R.layout.activity_login_relative);
        }

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> login());
    }

    private void login() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(this, "Welcome, " + username, Toast.LENGTH_SHORT).show();
    }
}
