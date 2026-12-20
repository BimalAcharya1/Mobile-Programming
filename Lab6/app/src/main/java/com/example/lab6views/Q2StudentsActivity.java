package com.example.lab6views;

import android.app.Dialog;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class Q2StudentsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q2_students);

        ListView listView = findViewById(R.id.listViewStudents);

        List<Student> students = new ArrayList<>();
        students.add(new Student("BCA-01", "Aarav Sharma", "Patan, Lalitpur"));
        students.add(new Student("BCA-02", "Sita Gurung", "New Baneshwor, Kathmandu"));
        students.add(new Student("BCA-03", "Bikash Thapa", "Suryabinayak, Bhaktapur"));
        students.add(new Student("BCA-04", "Nisha Rai", "Kirtipur, Kathmandu"));
        students.add(new Student("BCA-05", "Rohan Shrestha", "Kupondole, Lalitpur"));
        students.add(new Student("BCA-06", "Pooja Karki", "Chabahil, Kathmandu"));

        List<String> studentNames = new ArrayList<>();
        for (Student s : students) {
            studentNames.add(s.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                studentNames
        );
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) ->
                showStudentDialog(students.get(position))
        );
    }

    private void showStudentDialog(Student student) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_student_detail);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        TextView tvRoll = dialog.findViewById(R.id.tvDialogRoll);
        TextView tvName = dialog.findViewById(R.id.tvDialogName);
        TextView tvAddress = dialog.findViewById(R.id.tvDialogAddress);
        Button btnClose = dialog.findViewById(R.id.btnDialogClose);

        tvRoll.setText("Roll No: " + student.getRoll());
        tvName.setText("Name: " + student.getName());
        tvAddress.setText("Address: " + student.getAddress());

        btnClose.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }
}
