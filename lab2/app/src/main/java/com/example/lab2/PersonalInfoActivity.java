package com.example.lab2;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PersonalInfoActivity extends AppCompatActivity {

    private EditText etName, etAddress, etPhone, etAge;
    private RadioGroup rgGender;
    private CheckBox cbReading, cbSports, cbMusic, cbTravel;
    private Spinner spCountry;
    private TextView tvOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);

        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        etPhone = findViewById(R.id.etPhone);
        etAge = findViewById(R.id.etAge);
        rgGender = findViewById(R.id.rgGender);
        cbReading = findViewById(R.id.cbReading);
        cbSports = findViewById(R.id.cbSports);
        cbMusic = findViewById(R.id.cbMusic);
        cbTravel = findViewById(R.id.cbTravel);
        spCountry = findViewById(R.id.spCountry);
        tvOutput = findViewById(R.id.tvOutput);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> submit());
    }

    private void submit() {
        String name = etName.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String age = etAge.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(address)) {
            Toast.makeText(this, "Please enter name and address", Toast.LENGTH_SHORT).show();
            return;
        }

        int genderId = rgGender.getCheckedRadioButtonId();
        if (genderId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
            return;
        }
        String gender = ((RadioButton) findViewById(genderId)).getText().toString();

        StringBuilder hobbies = new StringBuilder();
        appendIfChecked(hobbies, cbReading, "Reading");
        appendIfChecked(hobbies, cbSports, "Sports");
        appendIfChecked(hobbies, cbMusic, "Music");
        appendIfChecked(hobbies, cbTravel, "Travelling");
        String hobbyText = hobbies.length() == 0 ? "None" : hobbies.toString();

        String country = spCountry.getSelectedItem().toString();

        String summary = "Name: " + name
                + "\nAddress: " + address
                + "\nPhone: " + phone
                + "\nAge: " + age
                + "\nGender: " + gender
                + "\nHobbies: " + hobbyText
                + "\nCountry: " + country;

        tvOutput.setText(summary);
        Toast.makeText(this, "Information submitted", Toast.LENGTH_SHORT).show();
    }

    private void appendIfChecked(StringBuilder sb, CheckBox cb, String label) {
        if (cb.isChecked()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(label);
        }
    }
}
