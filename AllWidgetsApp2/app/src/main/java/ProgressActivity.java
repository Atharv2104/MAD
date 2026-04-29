package com.example.allwidgetsapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

public class ProgressActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        ProgressBar p = findViewById(R.id.progress);
        Button b = findViewById(R.id.button);

        b.setOnClickListener(v -> p.setVisibility(View.VISIBLE));
    }
}