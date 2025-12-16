package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputLayout;

public class User1 extends AppCompatActivity {
    TextInputLayout name, contact, email;
    FloatingActionButton fb;
    Button sbmt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user1);

        name = findViewById(R.id.nametext3);
        contact = findViewById(R.id.contacttext3);
        email = findViewById(R.id.emailtext3);
        fb = findViewById(R.id.fbtn3);
        sbmt = findViewById(R.id.sbmt_add3);

        sbmt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nameValue = name.getEditText().getText().toString();
                String contactValue = contact.getEditText().getText().toString();
                String emailValue = email.getEditText().getText().toString();

                String res = new dbmanager3(User1.this).addrecord(nameValue, contactValue, emailValue);
                name.getEditText().setText("");
                contact.getEditText().setText("");
                email.getEditText().setText("");
                Toast.makeText(getApplicationContext(), res, Toast.LENGTH_SHORT).show();
            }
        });

        fb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), fetchdata3.class));  // Corrected class name
            }
        });
    }
}
