package com.example.allwidgetsapp;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class ToggleActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toggle);

        ToggleButton tb = findViewById(R.id.toggleButton);
        TextView tv = findViewById(R.id.textView);

        tb.setOnClickListener(v -> {
            if(tb.isChecked())
                tv.setText("Toggle is ON");
            else
                tv.setText("Toggle is OFF");
        });
    }
}