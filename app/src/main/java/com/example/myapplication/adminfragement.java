package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class adminfragement extends Fragment {
    Button Twowheeler1, fourwheeler1, threewheeler, Other;

    public adminfragement() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_adminfragment, container, false);
        Twowheeler1 = v.findViewById(R.id.twowheeler2);
        Twowheeler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), UserMainpage.class);
                startActivity(intent);
            }
        });
        fourwheeler1 = v.findViewById(R.id.FourWheeler2);
        fourwheeler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), fetchdata.class);
                startActivity(intent);
            }
        });
        threewheeler = v.findViewById(R.id.threeWheeler2);
        threewheeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), fatchdata2.class);
                startActivity(intent);
            }
        });
        Other = v.findViewById(R.id.Other2);
        Other.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), fetchdata3.class);
                startActivity(intent);
            }
        });
        return v;
    }
}
