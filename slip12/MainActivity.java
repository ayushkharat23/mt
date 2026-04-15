package com.example.palindromeapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText e1;
    Button b1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1 = findViewById(R.id.e1);
        b1 = findViewById(R.id.b1);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int n = Integer.parseInt(e1.getText().toString());
                int temp = n, rev = 0, rem;

                // Reverse number
                while (temp > 0) {
                    rem = temp % 10;
                    rev = rev * 10 + rem;
                    temp = temp / 10;
                }

                String result;
                if (n == rev) {
                    result = n + " is Palindrome";
                } else {
                    result = n + " is Not Palindrome";
                }

                // Show Alert Box
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Result");
                builder.setMessage(result);
                builder.setPositiveButton("OK", null);
                builder.show();
            }
        });
    }
}