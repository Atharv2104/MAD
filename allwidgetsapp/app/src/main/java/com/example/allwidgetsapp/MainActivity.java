package com.example.allwidgetsapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    ImageButton imageButton;
    CheckBox checkBox;
    RadioGroup radioGroup;
    ToggleButton toggleButton;
    TextView textView;
    Spinner spinner;
    Button submit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageButton = findViewById(R.id.imageButton);
        checkBox = findViewById(R.id.checkBox1);
        radioGroup = findViewById(R.id.radioGroup);
        toggleButton = findViewById(R.id.toggleButton);
        textView = findViewById(R.id.textView);
        spinner = findViewById(R.id.sp1);
        submit = findViewById(R.id.submit);

        // Spinner Setup
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(this,
                        R.array.names,
                        android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        // Toggle
        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(isChecked)
                textView.setText("Toggle is ON");
            else
                textView.setText("Toggle is OFF");
        });

        // Image Click
        imageButton.setOnClickListener(v ->
                Toast.makeText(this,"Image Clicked",Toast.LENGTH_SHORT).show());

        // Submit Button
        submit.setOnClickListener(v -> {

            String result = "";

            if(checkBox.isChecked())
                result += "Mobile Tech Selected\n";

            int id = radioGroup.getCheckedRadioButtonId();
            if(id != -1){
                RadioButton rb = findViewById(id);
                result += rb.getText()+" Selected\n";
            }

            result += "Spinner: "+spinner.getSelectedItem();

            Toast.makeText(this,result,Toast.LENGTH_LONG).show();
        });
    }
}