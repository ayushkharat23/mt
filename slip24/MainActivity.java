package com.example.a4a2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    CheckBox cb1,cb2,cb3,cb4,cb5;
    Button btn;
    TextView txt;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cb1=findViewById(R.id.cb1);
        cb2=findViewById(R.id.cb2);
        cb3=findViewById(R.id.cb3);
        cb4=findViewById(R.id.cb4);
        cb5=findViewById(R.id.cb5);
        btn=findViewById(R.id.btn);
        txt=findViewById(R.id.txt);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String result="";
                txt.setText("Selected Hobbies:\n");
                if(cb1.isChecked()){
                    result+=cb1.getText()+"\n";
                }
                if(cb2.isChecked()){
                    result+=cb2.getText()+"\n";
                }
                if(cb3.isChecked()){
                    result+=cb3.getText()+"\n";
                }
                if(cb4.isChecked()) {
                    result += cb4.getText() + "\n";
                }
                if(cb5.isChecked()) {
                    result += cb5.getText() + "\n";
                }
                txt.setText(result);
            }
        });
    }
}