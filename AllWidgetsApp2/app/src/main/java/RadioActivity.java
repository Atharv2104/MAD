package com.example.allwidgetsapp;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RadioActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_radio);

        RadioGroup rg = findViewById(R.id.radioGroup);

        rg.setOnCheckedChangeListener((group,id)->{
            if(id==R.id.r1)
                Toast.makeText(this,"HTML Selected",Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this,"JAVA Selected",Toast.LENGTH_SHORT).show();
        });
    }
}