package com.example.a4a4;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ListActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.util.List;
public class MainActivity extends ListActivity {
    String fruits[]={"Banana","Pineapple","Mango","Grapes","orange"};
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ArrayAdapter<String> adapter = new
                ArrayAdapter<>(this,android.R.layout.simple_list_item_1,fruits);
        setListAdapter(adapter);
    }
    public void onListItemClick(ListView parent, View v, int position, long id)
    {
        Toast.makeText(this,"You Select "+fruits[position], Toast.LENGTH_SHORT).show();
    }
}