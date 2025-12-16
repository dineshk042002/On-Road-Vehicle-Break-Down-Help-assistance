package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class admin extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        TextView username=(TextView) findViewById(R.id.username);
        TextView password=(TextView) findViewById(R.id.password);
        MaterialButton signin=(MaterialButton) findViewById(R.id.signin);

        signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (username.getText().toString().equals("") && password.getText().toString().equals("")) {
                    Toast.makeText(admin.this, "Login successful", Toast.LENGTH_SHORT).show();
                    Intent intent  = new Intent(getApplicationContext(), admin_detatils.class);
                    startActivity(intent);
                } else
                    Toast.makeText(admin.this, "login failed", Toast.LENGTH_SHORT).show();
            }
        });


    }
}