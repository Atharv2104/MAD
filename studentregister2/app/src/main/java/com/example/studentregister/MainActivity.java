package com.example.studentregistration;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etRoll, etEmail;
    RadioGroup rgGender;
    Spinner spCourse;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_register);

        // Initialize views
        etName = findViewById(R.id.etName);
        etRoll = findViewById(R.id.etRoll);
        etEmail = findViewById(R.id.etEmail);
        rgGender = findViewById(R.id.rgGender);
        spCourse = findViewById(R.id.spCourse);
        btnRegister = findViewById(R.id.btnRegister);

        // Spinner data
        String[] courses = {"Select Course", "BCA", "BSc", "BCom", "BE", "MCA"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                courses
        );
        spCourse.setAdapter(adapter);

        // Button click
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String roll = etRoll.getText().toString();
                String email = etEmail.getText().toString();

                int selectedId = rgGender.getCheckedRadioButtonId();
                String gender = "Not Selected";
                if (selectedId != -1) {
                    RadioButton rb = findViewById(selectedId);
                    gender = rb.getText().toString();
                }

                String course = spCourse.getSelectedItem().toString();

                // Simple validation
                if (name.isEmpty() || roll.isEmpty() || email.isEmpty() || course.equals("Select Course")) {
                    Toast.makeText(MainActivity.this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this,
                            "Registered Successfully\n\n" +
                                    "Name: " + name + "\n" +
                                    "Roll No: " + roll + "\n" +
                                    "Email: " + email + "\n" +
                                    "Gender: " + gender + "\n" +
                                    "Course: " + course,
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
