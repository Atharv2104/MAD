package com.example.allwidgetsapp;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CheckActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check);

        CheckBox cb = findViewById(R.id.checkBox1);

        cb.setOnClickListener(v -> {
            if(cb.isChecked())
                Toast.makeText(this,"Mobile Technology Selected",Toast.LENGTH_SHORT).show();
        });
    }
}