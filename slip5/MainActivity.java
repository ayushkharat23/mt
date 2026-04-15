
package com.example.implicitintent;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
public class MainActivity extends AppCompatActivity {
    Button btn1,btn2,btn3;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        btn1=findViewById(R.id.btn1);
        btn1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i=new Intent(Intent.ACTION_VIEW, 
Uri.parse("https://www.google.com"));
                startActivity(i);
            }
        });
        btn2=findViewById(R.id.btn2);
        btn2.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view){
                Intent i = new Intent(Intent.ACTION_VIEW,Uri.parse("tel:705784857"));
                startActivity(i);
            }
        });
        btn3=findViewById(R.id.btn3);
        btn3.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view){
                startActivity(new Intent(Intent.ACTION_VIEW, 
Uri.parse("geo:0,0?q=Nashik")));
            }
        });
    }
}