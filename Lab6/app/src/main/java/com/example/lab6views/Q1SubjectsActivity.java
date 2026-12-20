package com.example.lab6views;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Q1SubjectsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q1_subjects);

        ListView listView = findViewById(R.id.listViewSubjects);

        String[] subjects = {
                "1. Computer Fundamentals & Applications",
                "2. C Programming",
                "3. Data Structures and Algorithms",
                "4. Object Oriented Programming in Java",
                "5. Database Management System (DBMS)",
                "6. Operating Systems",
                "7. Software Engineering",
                "8. Web Technology",
                "9. Computer Networks",
                "10. Mobile Programming"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                subjects
        );
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, "Selected: " + subjects[position], Toast.LENGTH_SHORT).show()
        );
    }
}
