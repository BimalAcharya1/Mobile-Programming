package com.example.lab1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Extra key that tells LoginActivity which layout to show
    public static final String EXTRA_LAYOUT = "extra_layout";
    public static final String LAYOUT_RELATIVE = "relative";
    public static final String LAYOUT_ABSOLUTE = "absolute";
    public static final String LAYOUT_CONSTRAINT = "constraint";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnQ1Relative = findViewById(R.id.btnQ1Relative);
        Button btnQ1Absolute = findViewById(R.id.btnQ1Absolute);
        Button btnQ1Constraint = findViewById(R.id.btnQ1Constraint);
        Button btnQ2 = findViewById(R.id.btnQ2);
        Button btnQ3 = findViewById(R.id.btnQ3);

        btnQ1Relative.setOnClickListener(v -> openLogin(LAYOUT_RELATIVE));
        btnQ1Absolute.setOnClickListener(v -> openLogin(LAYOUT_ABSOLUTE));
        btnQ1Constraint.setOnClickListener(v -> openLogin(LAYOUT_CONSTRAINT));
        btnQ2.setOnClickListener(v -> startActivity(new Intent(this, TableActivity.class)));
        btnQ3.setOnClickListener(v -> startActivity(new Intent(this, CalculatorActivity.class)));
    }

    private void openLogin(String layoutType) {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.putExtra(EXTRA_LAYOUT, layoutType);
        startActivity(intent);
    }
}
