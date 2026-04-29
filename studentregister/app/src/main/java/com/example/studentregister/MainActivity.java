package com.example.studentregister;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etRoll;
    Button btnRegister;
    RadioButton rbMale, rbFemale;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etRoll = findViewById(R.id.etRoll);
        btnRegister = findViewById(R.id.btnRegister);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);

        btnRegister.setOnClickListener(v -> {
            String gender = rbMale.isChecked() ? "Male" : "Female";

            Toast.makeText(this,
                    "Registered Successfully",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
