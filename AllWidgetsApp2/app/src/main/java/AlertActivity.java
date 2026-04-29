package com.example.allwidgetsapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AlertActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alert);

        Button btn = findViewById(R.id.button);

        btn.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Do you want to close this application?")
                    .setCancelable(false)
                    .setPositiveButton("Yes",(d,id)-> finish())
                    .setNegativeButton("No",(d,id)-> d.cancel());

            builder.create().show();
        });
    }
}