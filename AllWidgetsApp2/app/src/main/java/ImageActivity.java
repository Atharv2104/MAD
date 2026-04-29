package com.example.allwidgetsapp;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ImageActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image);

        ImageButton img = findViewById(R.id.imageButton);

        img.setOnClickListener(v ->
                Toast.makeText(this,"Image Clicked",Toast.LENGTH_SHORT).show());
    }
}