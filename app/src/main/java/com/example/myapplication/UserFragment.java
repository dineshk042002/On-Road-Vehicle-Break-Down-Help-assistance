package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class UserFragment extends Fragment {
    Button Twowheeler1,fourwheeler1,threewheeler,Other;


    public UserFragment() {

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        View v = inflater.inflate(R.layout.fragment_user, container, false);
        Twowheeler1 = v.findViewById(R.id.twowheeler1);
        Twowheeler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),Machanic_information.class);
                startActivity(intent);
            }
        });
        fourwheeler1 = v.findViewById(R.id.FourWheeler1);
        fourwheeler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),FourWheeler.class);
                startActivity(intent);
            }
        });
        threewheeler = v.findViewById(R.id.threeWheeler1);
        threewheeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),User.class);
                startActivity(intent);
            }
        });
        Other = v.findViewById(R.id.Other);
        Other.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),User1.class);
                startActivity(intent);
            }
        });
        return v;
    }

}
