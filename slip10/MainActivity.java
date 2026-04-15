package com.example.a5b1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText username, password;
    Button loginBtn;
    LoginDB mydb;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.login);

        mydb = new LoginDB(this);

        loginBtn.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                String user = username.getText().toString();
                String pass = password.getText().toString();

                Cursor res = mydb.checkData(user,pass);
                if(res.getCount()>0) {

                    Toast.makeText(MainActivity.this,"Login Successful",Toast.LENGTH_SHORT).show();

                    Intent i = new Intent(MainActivity.this, welcome.class);
                    i.putExtra("username", user);
                    startActivity(i);

                } else {

                    Toast.makeText(MainActivity.this,"Invalid Username or Password",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}