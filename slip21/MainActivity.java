package com.example.a2b2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText f, m, l, s, a, e;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        f = findViewById(R.id.fname);
        m = findViewById(R.id.mname);
        l = findViewById(R.id.lname);
        s = findViewById(R.id.salary);   // changed from DOB → Salary
        a = findViewById(R.id.add);
        e = findViewById(R.id.email);
        b = findViewById(R.id.btn);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent i = new Intent(MainActivity.this, Second.class);

                i.putExtra("FN", f.getText().toString());
                i.putExtra("MN", m.getText().toString());
                i.putExtra("LN", l.getText().toString());
                i.putExtra("SAL", s.getText().toString());
                i.putExtra("ADD", a.getText().toString());
                i.putExtra("EMAIL", e.getText().toString());

                startActivity(i);
            }
        });
    }
}