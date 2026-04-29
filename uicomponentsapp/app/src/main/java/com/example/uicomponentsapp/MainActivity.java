package com.example.uicomponentsapp;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    Button closeBtn, rateBtn, showProgress, showDialog;
    RatingBar ratingBar;
    ProgressBar progress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        closeBtn = findViewById(R.id.closeBtn);
        rateBtn = findViewById(R.id.rateBtn);
        showProgress = findViewById(R.id.showProgress);
        showDialog = findViewById(R.id.showDialog);
        ratingBar = findViewById(R.id.ratingBar);
        progress = findViewById(R.id.progress);

        // Toast on start
        Toast.makeText(getApplicationContext(),
                "Welcome to Android Program",
                Toast.LENGTH_SHORT).show();

        // Alert Dialog
        closeBtn.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);

            builder.setMessage("Do you want to close this application?")
                    .setCancelable(false)
                    .setPositiveButton("Yes", (dialog, id) -> finish())
                    .setNegativeButton("No", (dialog, id) -> dialog.cancel());

            AlertDialog alert = builder.create();
            alert.setTitle("Alert");
            alert.show();
        });

        // RatingBar
        rateBtn.setOnClickListener(v -> {
            String rating = String.valueOf(ratingBar.getRating());
            Toast.makeText(getApplicationContext(),
                    "Rating: " + rating,
                    Toast.LENGTH_LONG).show();
        });

        // Show ProgressBar
        showProgress.setOnClickListener(v ->
                progress.setVisibility(View.VISIBLE)
        );

        // Progress Dialog
        showDialog.setOnClickListener(v -> {

            ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setCancelable(true);
            progressDialog.setMessage("File downloading...");
            progressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
            progressDialog.setProgress(0);
            progressDialog.setMax(100);
            progressDialog.show();
        });
    }
}