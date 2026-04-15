package com.example.poweravg;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText e1 = findViewById(R.id.e1);
        EditText e2 = findViewById(R.id.e2);
        
    }
    // Create Option Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Power");
        menu.add(0, 2, 0, "Average");
        return true;
    }
    // Handle Menu Click
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int a = Integer.parseInt(e1.getText().toString());
        int b = Integer.parseInt(e2.getText().toString());

        Intent i = new Intent(MainActivity.this, ResultActivity.class);

        switch (item.getItemId()) {

            case 1:
                int power = (int) Math.pow(a, b);
                i.putExtra("result", "Power is: " + power);
                break;

            case 2:
                float avg = (a + b) / 2.0f;
                i.putExtra("result", "Average is: " + avg);
                break;
        }

        startActivity(i);
        return true;
    }
}
