package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Machanicuserdetails extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_machanicuserdetails);

        Button button=findViewById(R.id.twowheeler1);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Machanicuserdetails.this, UserDetailsFetchData.class);
                startActivity(intent);
            }
        });
        Button button2 = findViewById(R.id.threewheeler1);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Machanicuserdetails.this, threewheelerfetchdata.class);
                startActivity(intent);
            }
        });
        Button button1 = findViewById(R.id.FourWheeler1);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Machanicuserdetails.this, fourwheelerfetchdata.class);
                startActivity(intent);
            }
        });
        Button button3 = findViewById(R.id.Other1);
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Machanicuserdetails.this, otherwheelerfetchdata.class);
                startActivity(intent);
            }
        });
    }
}