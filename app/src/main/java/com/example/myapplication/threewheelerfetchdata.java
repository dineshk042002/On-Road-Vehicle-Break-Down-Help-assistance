package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class threewheelerfetchdata extends AppCompatActivity {
    RecyclerView recyclerViewq;
    ArrayList<threewheelermodel> dataholder;
    threewheelermyadapter adapter;
    EditText searchBar;
    Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_threewheelerfetchdata);
        recyclerViewq = findViewById(R.id.threewheelerfetchdata);
        recyclerViewq.setLayoutManager(new LinearLayoutManager(this));
        searchBar = findViewById(R.id.searchBar1);
        searchButton = findViewById(R.id.searchButton1);

        dataholder = new ArrayList<>(); // Initialize the dataholder

        populateRecyclerView(); // Populate the RecyclerView with initial data

        // Set a TextWatcher for the search bar to dynamically filter data as the user types
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                filterData(charSequence.toString());
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });

        searchButton.setOnClickListener(view -> {
            // You can also perform a search when the button is clicked
            String query = searchBar.getText().toString();
            filterData(query);
        });
    }

    private void populateRecyclerView() {
        Cursor cursor = new threewheelermanager(this).readAllData();

        while (cursor.moveToNext()) {
            threewheelermodel obj = new threewheelermodel(cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getString(5));
            dataholder.add(obj);
        }

        adapter = new threewheelermyadapter(dataholder);
        recyclerViewq.setAdapter(adapter);
    }

    private void filterData(String query) {
        ArrayList<threewheelermodel> filteredData = new ArrayList<>();
        for (threewheelermodel item : dataholder) {
            if (item.getName().toLowerCase().contains(query.toLowerCase())) {
                filteredData.add(item);
            }
        }
        adapter = new threewheelermyadapter(filteredData);
        recyclerViewq.setAdapter(adapter);
    }
}
