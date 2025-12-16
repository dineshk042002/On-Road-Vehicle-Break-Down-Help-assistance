package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class googlemap extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_googlemap);

        EditText editTextStarting = findViewById(R.id.starting);
        EditText editTextEnding = findViewById(R.id.ending);
        Button button=findViewById(R.id.gtmap);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Starting = editTextStarting.getText().toString();
                String Ending = editTextEnding.getText().toString();
                if(Starting.equals("") && Ending.equals("")){
                    Toast.makeText(googlemap.this, "Enter the Both Start and Ending Point", Toast.LENGTH_SHORT).show();
                }
                else {
                    Uri uri = Uri.parse("https://www.google.com/maps/dir/"+ Starting + "/" + Ending);
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    intent.setPackage("com.google.android.apps.maps");
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);

                    }

                }

        });
    }
}