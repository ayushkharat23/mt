package com.example.a2b2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class Second extends AppCompatActivity {
    TextView e1,e2,e3,e4,e5,e6;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        e1=findViewById(R.id.e1);
        e2=findViewById(R.id.e2);
        e3=findViewById(R.id.e3);
        e4=findViewById(R.id.e4);
        e5=findViewById(R.id.e5);
        e6=findViewById(R.id.e6);

        Intent i= getIntent();

        e1.setText("Name : "+i.getStringExtra("First Name")+" "+i.getStringExtra("Middle Name")+" "+i.getStringExtra("Last Name"));
        e2.setText("Date of Birth: "+i.getStringExtra("DOB"));
        e3.setText("Address: "+i.getStringExtra("Address"));
        e4.setText("E-mailId: "+i.getStringExtra("E-Mail"));

    }
}