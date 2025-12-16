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

public class UserDetailsFetchData extends AppCompatActivity {
    RecyclerView recyclerViewq;
    ArrayList<twowheelermodel> dataholder;
    usermyadapter adapter;
    EditText searchBar;
    Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details_fetch_data);
        recyclerViewq = findViewById(R.id.UserDetailsFetch);
        recyclerViewq.setLayoutManager(new LinearLayoutManager(this));
        searchBar = findViewById(R.id.searchBar);
        searchButton = findViewById(R.id.searchButton);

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
        Cursor cursor = new userdbmanager(this).readalldata();

        while (cursor.moveToNext()) {
            twowheelermodel obj = new twowheelermodel(cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getString(5));
            dataholder.add(obj);
        }

        adapter = new usermyadapter(dataholder);
        recyclerViewq.setAdapter(adapter);
    }

    private void filterData(String query) {
        ArrayList<twowheelermodel> filteredData = new ArrayList<>();
        for (twowheelermodel item : dataholder) {
            if (item.getName().toLowerCase().contains(query.toLowerCase())) {
                filteredData.add(item);
            }
        }
        adapter = new usermyadapter(filteredData);
        recyclerViewq.setAdapter(adapter);
    }
}
