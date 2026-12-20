package com.example.lab2;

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
        Button btnMultiply = findViewById(R.id.btnMultiply);
        Button btnDivide = findViewById(R.id.btnDivide);

        btnMultiply.setOnClickListener(v -> {
            Double[] nums = readNumbers();
            if (nums == null) return;
            tvResult.setText(String.format(Locale.US,
                    "Multiplication Result: %.2f", nums[0] * nums[1]));
        });

        btnDivide.setOnClickListener(v -> {
            Double[] nums = readNumbers();
            if (nums == null) return;
            if (nums[1] == 0) {
                Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                return;
            }
            tvResult.setText(String.format(Locale.US,
                    "Division Result: %.2f", nums[0] / nums[1]));
        });
    }

    // Returns {first, second}, or null if either input is empty
    private Double[] readNumbers() {
        String a = etNumber1.getText().toString().trim();
        String b = etNumber2.getText().toString().trim();

        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(b)) {
            Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
            return null;
        }
        return new Double[]{Double.parseDouble(a), Double.parseDouble(b)};
    }
}
