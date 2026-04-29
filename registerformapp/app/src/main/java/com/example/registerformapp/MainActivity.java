package com.example.registerformapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText name, email, password;
    RadioGroup radioGroup;
    Button register;
    String TAG = "LIFECYCLE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG,"onCreate Called");

        name = findViewById(R.id.etName);
        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        radioGroup = findViewById(R.id.radioGroup);
        register = findViewById(R.id.btnRegister);

        Toast.makeText(this,"onCreate Called",Toast.LENGTH_SHORT).show();

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String userName = name.getText().toString();
                String userEmail = email.getText().toString();
                String userPass = password.getText().toString();
                int selectedId = radioGroup.getCheckedRadioButtonId();

                if(userName.isEmpty() || userEmail.isEmpty() || userPass.isEmpty() || selectedId == -1){
                    Toast.makeText(MainActivity.this,"Fill all fields",Toast.LENGTH_SHORT).show();
                }
                else{
                    RadioButton gender = findViewById(selectedId);
                    Toast.makeText(MainActivity.this,
                            "Registered: "+userName+"\nGender: "+gender.getText(),
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG,"onStart Called");
        Toast.makeText(this,"onStart Called",Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG,"onResume Called");
        Toast.makeText(this,"onResume Called",Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG,"onPause Called");
        Toast.makeText(this,"onPause Called",Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG,"onStop Called");
        Toast.makeText(this,"onStop Called",Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG,"onRestart Called");
        Toast.makeText(this,"onRestart Called",Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG,"onDestroy Called");
        Toast.makeText(this,"onDestroy Called",Toast.LENGTH_SHORT).show();
    }
}
