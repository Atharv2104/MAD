package com.example.allwidgetsapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnImage).setOnClickListener(v ->
                startActivity(new Intent(this, ImageActivity.class)));

        findViewById(R.id.btnCheck).setOnClickListener(v ->
                startActivity(new Intent(this, CheckActivity.class)));

        findViewById(R.id.btnRadio).setOnClickListener(v ->
                startActivity(new Intent(this, RadioActivity.class)));

        findViewById(R.id.btnToggle).setOnClickListener(v ->
                startActivity(new Intent(this, ToggleActivity.class)));

        findViewById(R.id.btnSpinner).setOnClickListener(v ->
                startActivity(new Intent(this, SpinnerActivity.class)));

        findViewById(R.id.btnAlert).setOnClickListener(v ->
                startActivity(new Intent(this, AlertActivity.class)));

        findViewById(R.id.btnRating).setOnClickListener(v ->
                startActivity(new Intent(this, RatingActivity.class)));

        findViewById(R.id.btnProgress).setOnClickListener(v ->
                startActivity(new Intent(this, ProgressActivity.class)));
    }
}