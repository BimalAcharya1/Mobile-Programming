package com.example.lab1;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class CalculatorActivity extends AppCompatActivity {

    private EditText etNumber1, etNumber2;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        tvResult = findViewById(R.id.tvResult);
        Button btnAdd = findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(v -> addNumbers());
    }

    private void addNumbers() {
        String a = etNumber1.getText().toString().trim();
        String b = etNumber2.getText().toString().trim();

        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(b)) {
            Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        double sum = Double.parseDouble(a) + Double.parseDouble(b);
        tvResult.setText(String.format(Locale.US, "Result: %.2f", sum));
    }
}
