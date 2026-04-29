package com.example.myapplicationactivity;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Load Fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new Fragment1())
                .commit();
    }
}
