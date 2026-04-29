package com.example.seekbarapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    SeekBar seekbar;
    TextView Text_message;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Text_message = findViewById(R.id.t);
        seekbar = findViewById(R.id.seekbar);

        seekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Increase text size dynamically
                Text_message.setTextSize(progress + 10);

                // Optional: show current value
                Text_message.setText("Text Size: " + (progress + 10));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Called when user starts touching
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Called when user stops touching
            }
        });
    }
}