package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputLayout;

public class FourWheeler extends AppCompatActivity {
    TextInputLayout name, contact, email;
    FloatingActionButton fb;
    Button sbmt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_four_wheeler);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        name = (TextInputLayout) findViewById(R.id.nametext2);
        contact = (TextInputLayout) findViewById(R.id.contacttext2);
        email = (TextInputLayout) findViewById(R.id.emailtext2);
        fb = (FloatingActionButton) findViewById(R.id.fbtn2);
        sbmt = (Button) findViewById(R.id.sbmt_add2);

        sbmt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                processinsert(name.getEditText().getText().toString(), contact.getEditText().getText().toString(), email.getEditText().getText().toString());
            }
        });
        fb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(),fatchdata2.class));
            }
        });
    }

    private void processinsert(String n, String c, String e) {
        String res = new dbmanager2(this).addrecord(n, c, e);
        name.getEditText().setText("");
        contact.getEditText().setText("");
        email.getEditText().setText("");
        Toast.makeText(getApplicationContext(), res, Toast.LENGTH_SHORT).show();
    }
}
