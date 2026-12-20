package com.example.lab2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

// The visiting card layout is fully defined in XML (strings.xml holds the sample data).
public class VisitingCardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visiting_card);
    }
}
