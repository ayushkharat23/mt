package com.example.a3c1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity {
    EditText e1,e2;
    Button btn;
    TextView t1;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1=findViewById(R.id.e1);
        e2=findViewById(R.id.e2);
        btn=findViewById(R.id.btn);
        t1=findViewById(R.id.txt);
        

        btn.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view){
                int num1 = Integer.parseInt(e1.getText().toString());
                int num2 = Integer.parseInt(e2.getText().toString());

                if(num1>10 && num2>10){
                    Toast.makeText(MainActivity.this,"Both numbers are greater than 10. Enter New Numbers!",Toast.LENGTH_LONG).show();
                    e1.setText("");
                    e2.setText("");
                    t1.setText("");
                }else{
                    t1.setText("Number 1 is "+num1+"\n Number 2 is "+num2);
                }
            }
        });
    }
}