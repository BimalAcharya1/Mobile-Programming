package com.example.lab6views;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnQ1).setOnClickListener(v -> startActivity(new Intent(this, Q1SubjectsActivity.class)));
        findViewById(R.id.btnQ2).setOnClickListener(v -> startActivity(new Intent(this, Q2StudentsActivity.class)));
        findViewById(R.id.btnQ3).setOnClickListener(v -> startActivity(new Intent(this, Q3FruitsActivity.class)));
        findViewById(R.id.btnQ4).setOnClickListener(v -> startActivity(new Intent(this, Q4AppsActivity.class)));
        findViewById(R.id.btnQ5).setOnClickListener(v -> startActivity(new Intent(this, Q5EmployeesActivity.class)));
    }
}
