package com.example.a2b2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText f,m,l,d,a,e;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        f=findViewById(R.id.fname);
        m=findViewById(R.id.mname);
        l=findViewById(R.id.lname);
        d=findViewById(R.id.dob);
        a=findViewById(R.id.add);
        e=findViewById(R.id.email);
        b=findViewById(R.id.btn);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String FN=f.getText().toString();
                String MN=m.getText().toString();
                String LN=l.getText().toString();
                String DB=d.getText().toString();
                String AD=a.getText().toString();
                String EM=e.getText().toString();

                Intent i= new Intent(MainActivity.this, Second.class);
                i.putExtra("First Name",FN);
                i.putExtra("Middle Name",MN);
                i.putExtra("Last Name",LN);
                i.putExtra("DOB",DB);
                i.putExtra("Address",AD);
                i.putExtra("E-Mail",EM);
                startActivity(i);

            }
        });
    }
}