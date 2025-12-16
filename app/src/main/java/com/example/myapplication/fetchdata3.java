package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class fetchdata3 extends AppCompatActivity {
    RecyclerView recyclerViewq;
    ArrayList<model3> dataholder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fetchdata3);
        recyclerViewq = findViewById(R.id.recview3);
        recyclerViewq.setLayoutManager(new LinearLayoutManager(this));
        Cursor cursor = new dbmanager3(this).readalldata();
        dataholder = new ArrayList<>();

        while (cursor.moveToNext()) {
            model3 obj = new model3(cursor.getString(1), cursor.getString(2), cursor.getString(3));
            dataholder.add(obj);
        }

        myadapter4 adapter = new myadapter4(this, dataholder);
        recyclerViewq.setAdapter(adapter);
    }
}
