package com.example.myapplication;




import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText name, email, age;
    RadioGroup genderGroup;
    Button submit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.etName);
        email = findViewById(R.id.etEmail);
        age = findViewById(R.id.etAge);
        genderGroup = findViewById(R.id.rgGender);
        submit = findViewById(R.id.btnSubmit);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String n = name.getText().toString();
                String e = email.getText().toString();
                String a = age.getText().toString();

                int selectedGenderId = genderGroup.getCheckedRadioButtonId();

                if (n.isEmpty() || e.isEmpty() || a.isEmpty() || selectedGenderId == -1) {
                    Toast.makeText(MainActivity.this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT).show();
                } else {
                    RadioButton gender = findViewById(selectedGenderId);
                    String g = gender.getText().toString();

                    Toast.makeText(MainActivity.this,
                            "Name: " + n + "\nEmail: " + e +
                                    "\nAge: " + a + "\nGender: " + g,
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
