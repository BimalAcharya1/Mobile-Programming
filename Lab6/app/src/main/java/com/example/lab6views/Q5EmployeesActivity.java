package com.example.lab6views;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class Q5EmployeesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q5_employees);

        RecyclerView recyclerView = findViewById(R.id.recyclerViewEmployees);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("EMP-101", "Ramesh Adhikari", "Lalitpur", 65000));
        employees.add(new Employee("EMP-102", "Sunita Tamang", "Kathmandu", 72000));
        employees.add(new Employee("EMP-103", "Prakash KC", "Bhaktapur", 58000));
        employees.add(new Employee("EMP-104", "Anita Magar", "Pokhara", 80000));
        employees.add(new Employee("EMP-105", "Dipesh Poudel", "Biratnagar", 62500));

        EmployeeAdapter adapter = new EmployeeAdapter(employees);
        recyclerView.setAdapter(adapter);
    }
}
