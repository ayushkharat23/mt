package com.example.a5b1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class welcome extends AppCompatActivity {

    TextView text;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        text = findViewById(R.id.textView);

        String user = getIntent().getStringExtra("username");

        text.setText("Welcome " + user);
    }
}