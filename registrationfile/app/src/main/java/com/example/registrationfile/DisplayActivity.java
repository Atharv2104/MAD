package com.example.registrationfile;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.io.FileInputStream;

public class DisplayActivity extends AppCompatActivity {

    TableLayout tableLayout;
    String fileName = "users.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        tableLayout = findViewById(R.id.tableLayout);

        loadData();
    }

    private void loadData() {
        try {
            FileInputStream fis = openFileInput(fileName);
            int i;
            StringBuilder data = new StringBuilder();

            while ((i = fis.read()) != -1) {
                data.append((char) i);
            }
            fis.close();

            String[] rows = data.toString().split("\n");

            // HEADER
            TableRow header = new TableRow(this);
            header.addView(createText("Name"));
            header.addView(createText("Email"));
            header.addView(createText("Phone"));
            tableLayout.addView(header);

            // DATA
            for (String row : rows) {
                String[] cols = row.split(",");

                if (cols.length == 3) {
                    TableRow tr = new TableRow(this);

                    tr.addView(createText(cols[0]));
                    tr.addView(createText(cols[1]));
                    tr.addView(createText(cols[2]));

                    tableLayout.addView(tr);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private TextView createText(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setPadding(10, 10, 10, 10);
        return tv;
    }
}