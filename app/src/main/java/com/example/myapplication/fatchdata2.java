package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class fatchdata2 extends AppCompatActivity {
    RecyclerView recyclerViewq;
    ArrayList<model2> dataholder;
    EditText searchEditText;
    myadapter3 adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fatchdata2);

        recyclerViewq = findViewById(R.id.recview2);
        recyclerViewq.setLayoutManager(new LinearLayoutManager(this));

        dataholder = new ArrayList<>();
        Cursor cursor = new dbmanager2(this).readalldata();

        while (cursor.moveToNext()) {
            model2 obj = new model2(cursor.getString(1), cursor.getString(2), cursor.getString(3));
            dataholder.add(obj);
        }

        adapter = new myadapter3(this, dataholder);
        recyclerViewq.setAdapter(adapter);
    }
}
