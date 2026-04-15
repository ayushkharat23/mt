package com.example.customerapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText e1, e2, e3;
    Button b1, b2;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1 = findViewById(R.id.e1); // id
        e2 = findViewById(R.id.e2); // name
        e3 = findViewById(R.id.e3); // address

        b1 = findViewById(R.id.b1); // insert
        b2 = findViewById(R.id.b2); // show

        db = new DatabaseHelper(this);

        // Insert Button
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int id = Integer.parseInt(e1.getText().toString());
                String name = e2.getText().toString();
                String address = e3.getText().toString();

                db.insertData(id, name, address);

                showMessage("Success", "Customer Inserted");
            }
        });

        // Show Button
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Cursor c = db.getData();

                if (c.getCount() == 0) {
                    showMessage("Error", "No Data Found");
                    return;
                }

                StringBuffer buffer = new StringBuffer();

                while (c.moveToNext()) {
                    buffer.append("ID: " + c.getString(0) + "\n");
                    buffer.append("Name: " + c.getString(1) + "\n");
                    buffer.append("Address: " + c.getString(2) + "\n\n");
                }

                showMessage("Customer Details", buffer.toString());
            }
        });
    }

    // Alert Box Method
    public void showMessage(String title, String msg) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(msg);
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}