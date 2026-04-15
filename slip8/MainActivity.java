package com.example.a4b4;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText e1 = findViewById(R.id.e1);
        Button b1 = findViewById(R.id.b1);
        TextView t1 = findViewById(R.id.t1);

        registerForContextMenu(b1);
    }

    // Create Context Menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        
        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Select Operation");
        menu.add(0, 1, 0, "Find Factorial");
        menu.add(0, 2, 0, "Sum of Digits");
    }

    // Handle Context Menu Click
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        int n = Integer.parseInt(e1.getText().toString());

        switch (item.getItemId()) {

            case 1:
                int fact = 1;
                for (int i = 1; i <= n; i++) {
                    fact *= i;
                }
                t1.setText("Factorial of " + n + " is: " + fact);
                break;

            case 2:
                int sum = 0, rem;

                while (n > 0) {
                    rem = n % 10;
                    sum = sum + rem;
                    n = n / 10;
                }
                t1.setText("Sum of digits is: " + sum);
                break;
        }
        return true;
    }
}