package com.example.slip2;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView dis;
    double first=0;
    char op;
    boolean newNum=true;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dis = findViewById(R.id.display);

    }

    public void numClick(View v) {
        Button b=(Button) v;
        if(newNum)
        {
            dis.setText("");
            newNum=false;
        }
        dis.append(b.getText());
    }

    public void opClick(View v) {
        Button b=(Button) v;
        first=Double.parseDouble(dis.getText().toString());
        op=b.getText().toString().charAt(0);
        newNum=true;
    }

    public void Equal(View v) {
        double second= Double.parseDouble(dis.getText().toString());
        double res=0;

        switch (op)
        {
            case '+': res=first+second;break;
            case '-': res=first-second;break;
            case '*': res=first*second;break;
            case '/': res=first/second;break;
        }
        dis.setText(String.valueOf(res));
        newNum=true;
    }

    public void Clear(View v) {
        dis.setText("0");
        first=0;
        newNum=true;
    }
}
