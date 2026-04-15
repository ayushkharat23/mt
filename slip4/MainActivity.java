package com.example.a5c1;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    DatabaseStudent mydb;
    EditText e1,e2;
    Button b1,b2;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        e1=findViewById(R.id.e1);
        e2=findViewById(R.id.e2);

        b1=findViewById(R.id.b1);
        b2=findViewById(R.id.b2);
      
        mydb = new DatabaseStudent(this);

        b1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if(e1.getText().toString().isEmpty() || e2.getText().toString().isEmpty())
                {
                    Toast.makeText(MainActivity.this,"Please enter all fields",Toast.LENGTH_LONG).show();
                    return;
                }
                boolean isInserted = mydb.insertData(Integer.parseInt(e1.getText().toString()),e2.getText().toString());

                if(isInserted==true)
                {
                    Toast.makeText(MainActivity.this,"Data Inserted",Toast.LENGTH_LONG).show();
                }
                else
                {
                    Toast.makeText(MainActivity.this,"Data Not Inserted",Toast.LENGTH_LONG).show();

                }
            }
        });

        b2.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {
                Cursor res = mydb.getAllData();
                if(res.getCount()==0)
                {
                    showMessage("Error","Nothing Found");
                    return;
                }
                StringBuffer buffer = new StringBuffer();
                while(res.moveToNext())
                {
                    buffer.append("\nRoll No : "+res.getInt(0)+"\n");
                    buffer.append("Name : "+res.getString(1)+"\n");
                }
                showMessage("Data",buffer.toString());
            }
        });

        
    }

    public void showMessage(String title, String message)
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.show();
    }
}