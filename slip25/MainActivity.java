package com.example.a4b1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    EditText no;
    RadioGroup rGroup;
    Button btn;
    TextView result;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        no=findViewById(R.id.no);
        rGroup=findViewById(R.id.rGroup);
        btn=findViewById(R.id.btn);
        result= findViewById(R.id.result);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                int num = Integer.parseInt(no.getText().toString());
                int checkedId = rGroup.getCheckedRadioButtonId();
                String res="";
                if(checkedId == R.id.evenOdd){
                    if(num%2==0)
                        res="Number is Even";
                    else
                        res="Number is Odd";
                }
                else if(checkedId == R.id.posNeg){
                    if(num>0){
                        res="Number is Postive";
                    }else if(num<0){
                        res="Number is Negative";
                    }else{
                        res="Number is Zero";
                    }
                }
                else if(checkedId == R.id.sqr){
                    res="Square: "+(num*num);
                }
                else {
                    int fact=1;
                    for (int i=1;i<=num;i++){
                        fact=fact*i;
                    }
                    res="Factorial: "+fact;
                }
                result.setText(res);
            }
        });
    }
}  