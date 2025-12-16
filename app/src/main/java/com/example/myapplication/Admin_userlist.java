package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class Admin_userlist extends Fragment {
    Button Twowheeler1, fourwheeler1, threewheeler, Other;

    public Admin_userlist() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_admin_userlist, container, false);
        Twowheeler1 = v.findViewById(R.id.twowheeler3);
        Twowheeler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), UserDetailsFetchData.class);
                startActivity(intent);
            }
        });
        fourwheeler1 = v.findViewById(R.id.FourWheeler3);
        fourwheeler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), threewheelerfetchdata.class);
                startActivity(intent);
            }
        });
        threewheeler = v.findViewById(R.id.threeWheeler3);
        threewheeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), fourwheelerfetchdata.class);
                startActivity(intent);
            }
        });
        Other = v.findViewById(R.id.Other3);
        Other.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), otherwheelerfetchdata.class);
                startActivity(intent);
            }
        });
        return v;
    }
}
