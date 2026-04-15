package com.example.a2b2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class Second extends AppCompatActivity {

    TextView t1, t2, t3, t4, t5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        t1 = findViewById(R.id.t1);
        t2 = findViewById(R.id.t2);
        t3 = findViewById(R.id.t3);
        t4 = findViewById(R.id.t4);
        t5 = findViewById(R.id.t5);

        String fn = getIntent().getStringExtra("FN");
        String mn = getIntent().getStringExtra("MN");
        String ln = getIntent().getStringExtra("LN");
        String sal = getIntent().getStringExtra("SAL");
        String add = getIntent().getStringExtra("ADD");
        String email = getIntent().getStringExtra("EMAIL");

        t1.setText("Name: " + fn + " " + mn + " " + ln);
        t2.setText("Salary: " + sal);
        t3.setText("Address: " + add);
        t4.setText("Email: " + email);
    }
}