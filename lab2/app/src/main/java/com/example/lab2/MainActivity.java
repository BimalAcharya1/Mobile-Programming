package com.example.lab2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnQ1 = findViewById(R.id.btnQ1);
        Button btnQ2 = findViewById(R.id.btnQ2);
        Button btnQ3 = findViewById(R.id.btnQ3);
        Button btnQ4 = findViewById(R.id.btnQ4);

        btnQ1.setOnClickListener(v -> open(CalculatorActivity.class));
        btnQ2.setOnClickListener(v -> open(RectangleActivity.class));
        btnQ3.setOnClickListener(v -> open(PersonalInfoActivity.class));
        btnQ4.setOnClickListener(v -> open(VisitingCardActivity.class));
    }

    private void open(Class<?> target) {
        startActivity(new Intent(this, target));
    }
}
