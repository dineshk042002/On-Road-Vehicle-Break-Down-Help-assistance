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

public class fourwheelerfetchdata extends AppCompatActivity {
    RecyclerView recyclerViewq;
    ArrayList<fourwheelermodel> dataholder;
    fourwheelermyadapter adapter;
    EditText searchBar;
    Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fourwheelerfetchdata);
        recyclerViewq = findViewById(R.id.fourwheelerfetchdata);
        recyclerViewq.setLayoutManager(new LinearLayoutManager(this));
        searchBar = findViewById(R.id.searchBar2);
        searchButton = findViewById(R.id.searchButton2);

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
        Cursor cursor = new fourwheelerdbmanger(this).readalldata();

        while (cursor.moveToNext()) {
            fourwheelermodel obj = new fourwheelermodel(cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getString(5));
            dataholder.add(obj);
        }

        adapter = new fourwheelermyadapter(dataholder);
        recyclerViewq.setAdapter(adapter);
    }

    private void filterData(String query) {
        ArrayList<fourwheelermodel> filteredData = new ArrayList<>();
        for (fourwheelermodel item : dataholder) {
            if (item.getName().toLowerCase().contains(query.toLowerCase())) {
                filteredData.add(item);
            }
        }
        adapter = new fourwheelermyadapter(filteredData);
        recyclerViewq.setAdapter(adapter);
    }
}
