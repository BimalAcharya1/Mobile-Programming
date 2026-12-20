package com.example.lab2;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class RectangleActivity extends AppCompatActivity {

    private EditText etLength, etBreadth;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rectangle);

        etLength = findViewById(R.id.etLength);
        etBreadth = findViewById(R.id.etBreadth);
        tvResult = findViewById(R.id.tvResult);
        Button btnArea = findViewById(R.id.btnArea);
        Button btnPerimeter = findViewById(R.id.btnPerimeter);

        btnArea.setOnClickListener(v -> {
            Double[] dims = readDimensions();
            if (dims == null) return;
            double area = dims[0] * dims[1];
            tvResult.setText(String.format(Locale.US, "Area: %.2f", area));
        });

        btnPerimeter.setOnClickListener(v -> {
            Double[] dims = readDimensions();
            if (dims == null) return;
            double perimeter = 2 * (dims[0] + dims[1]);
            tvResult.setText(String.format(Locale.US, "Perimeter: %.2f", perimeter));
        });
    }

    // Returns {length, breadth}, or null if either field is empty
    private Double[] readDimensions() {
        String l = etLength.getText().toString().trim();
        String b = etBreadth.getText().toString().trim();

        if (TextUtils.isEmpty(l) || TextUtils.isEmpty(b)) {
            Toast.makeText(this, "Enter length and breadth", Toast.LENGTH_SHORT).show();
            return null;
        }
        return new Double[]{Double.parseDouble(l), Double.parseDouble(b)};
    }
}
