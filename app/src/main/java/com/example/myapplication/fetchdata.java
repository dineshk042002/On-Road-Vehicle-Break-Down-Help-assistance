package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class fetchdata extends AppCompatActivity {

    RecyclerView recyclerViewq;
    ArrayList<model1> dataholder;
    EditText searchEditText;
    myadapter2 adapter; // Replace with your actual adapter class

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fetchdata);

        recyclerViewq = findViewById(R.id.recview1);
        recyclerViewq.setLayoutManager(new LinearLayoutManager(this));

        // Make sure to have this EditText in your XML layout

        dataholder = new ArrayList<>();
        Cursor cursor = new dbmanager1(this).readalldata();

        while (cursor.moveToNext()) {
            model1 obj = new model1(cursor.getString(1), cursor.getString(2), cursor.getString(3));
            dataholder.add(obj);
        }

        adapter = new myadapter2(this, dataholder);
        recyclerViewq.setAdapter(adapter);

    }

}
