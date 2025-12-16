package com.example.myapplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.ktx.Firebase;

public class Machanic_Details extends AppCompatActivity {
    Button submitbtn;
    Button dinesh11;
    EditText name, email, phone;
    DatabaseReference databaseUsers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_machanic_details);
        submitbtn = findViewById(R.id.submitbtn);
        dinesh11 = findViewById(R.id.dinesh11);
        name = findViewById(R.id.edtname);
        email = findViewById(R.id.edtemail);
        phone = findViewById(R.id.edtphone);
        databaseUsers = FirebaseDatabase.getInstance().getReference();

        submitbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                InsertData();
            }
        });

            dinesh11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Machanic_Details.this,Userlist.class));
                finish();
            }
        });
    }
    private void InsertData(){
        String username = name.getText().toString();
        String useremail = email.getText().toString();
        String userphone = phone.getText().toString();
        String id = databaseUsers.push().getKey();

        Details details = new Details(username,useremail,userphone);
        databaseUsers.child("Details").child(id).setValue(details)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful())
                        {
                            Toast.makeText(Machanic_Details.this, "Inserted Data", Toast.LENGTH_SHORT).show();
                        }

                    }
                });
        }
    }

