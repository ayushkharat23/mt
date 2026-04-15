package com.example.a4a1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ToggleButton;
public class MainActivity extends AppCompatActivity {
    ImageView bulb;
    ToggleButton toggle_button;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bulb = findViewById(R.id.img);
        toggle_button = findViewById(R.id.toggle_button);
        toggle_button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {


                if (toggle_button.isChecked()) {
                    bulb.setImageResource(R.drawable.bulb_on);
                } else {
                    bulb.setImageResource(R.drawable.bulb_off);
                }
            }

        });
    }
}