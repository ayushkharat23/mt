package com.example.a4b2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    EditText string;
    RadioGroup rGroup;
    Button btn;
    TextView result;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        string=findViewById(R.id.string);
        rGroup=findViewById(R.id.rGroup);
        btn=findViewById(R.id.btn);
        result= findViewById(R.id.result);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String str = string.getText().toString();
                int checkedId = rGroup.getCheckedRadioButtonId();
                String res="";
                if(checkedId == R.id.upperCase){
                    res = str.toUpperCase();
                }
                else if(checkedId == R.id.lowerCase){
                    res=str.toLowerCase();
                }
                else if(checkedId == R.id.right){
                    res = str.substring(str.length() - 5);
                }
                else {
                    res= str.substring(0,5);
                }
                result.setText(res);
            }
        });
    }
}