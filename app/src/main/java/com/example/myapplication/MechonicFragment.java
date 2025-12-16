package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class MechonicFragment extends Fragment {
    Button Twowheeler,fourwheeler,threewheeler,other;


    public MechonicFragment() {

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        View v = inflater.inflate(R.layout.fragment_mechonic, container, false);
        Twowheeler = v.findViewById(R.id.twowheeler);
        Twowheeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),UserMainpage.class);
                startActivity(intent);
            }
        });
        fourwheeler = v.findViewById(R.id.FourWheeler);
        fourwheeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),fetchdata.class);
                startActivity(intent);
            }
        });
        threewheeler = v.findViewById(R.id.threewheeler);
        threewheeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),fatchdata2.class);
                startActivity(intent);
            }
        });
        other = v.findViewById(R.id.Other);
        other.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),fetchdata3.class);
                startActivity(intent);
            }
        });
        return v;

    }

    }
