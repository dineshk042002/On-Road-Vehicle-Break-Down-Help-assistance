package com.example.myapplication;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Random;

public class threewheelerbooking extends AppCompatActivity {
    TextInputLayout name, email, contact, address, country;
    FloatingActionButton fb;
    Button sbmt, otpButton;
    EditText otpEditText;
    String generatedOTP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_threewheelerbooking);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        name = findViewById(R.id.name1);
        contact = findViewById(R.id.Contect1);
        email = findViewById(R.id.Email1);
        address = findViewById(R.id.Address1);
        country = findViewById(R.id.country1);
        sbmt = findViewById(R.id.Booking1);
        fb = findViewById(R.id.fbtn6);
        otpButton = findViewById(R.id.otpButton1);
        otpEditText = findViewById(R.id.otpEditText1);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, 1);
        }

        sbmt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String enteredOTP = otpEditText.getText().toString();

                if (enteredOTP.equals(generatedOTP)) {
                    processInsert(
                            name.getEditText().getText().toString(),
                            contact.getEditText().getText().toString(),
                            email.getEditText().getText().toString(),
                            address.getEditText().getText().toString(),
                            country.getEditText().getText().toString()
                    );

                    // Send a notification
                    sendNotification("Booking Confirmation", "Your booking has been confirmed");
                } else {
                    Toast.makeText(getApplicationContext(), "Incorrect OTP. Insert failed.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        fb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), threewheelerfetchdata.class));
            }
        });

        otpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generatedOTP = generateRandomOTP();
                String phoneNumber = contact.getEditText().getText().toString();
                String otpMessage = "Your OTP: " + generatedOTP;

                // Check the phone number format (e.g., add a country code if necessary)
                // Ensure that you have replaced 'your_sms_gateway_here' with the actual SMS gateway.
                sendOTPMessage(phoneNumber, otpMessage);
                Toast.makeText(getApplicationContext(), "OTP sent to " + phoneNumber, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void processInsert(String n, String c, String e, String d, String k) {
        String res = new threewheelermanager(this).addRecord(n, c, e, d, k);
        name.getEditText().setText("");
        contact.getEditText().setText("");
        email.getEditText().setText("");
        address.getEditText().setText("");
        country.getEditText().setText("");
        otpEditText.setText("");
        Toast.makeText(getApplicationContext(), res, Toast.LENGTH_SHORT).show();
    }

    private String generateRandomOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    private void sendOTPMessage(String phoneNumber, String message) {
        try {
            if (!phoneNumber.startsWith("+")) {
                phoneNumber = "+" + phoneNumber;
            }

            // Replace 'your_sms_gateway_here' with the actual SMS gateway.
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNumber, null, message, null, null);
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Failed to send OTP", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void sendNotification(String title, String message) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "default_channel")
                .setSmallIcon(R.drawable.car1)
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        Intent resultIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, resultIntent, PendingIntent.FLAG_UPDATE_CURRENT);
        builder.setContentIntent(pendingIntent);

        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel("default_channel", "Default Channel", NotificationManager.IMPORTANCE_DEFAULT);
            notificationManager.createNotificationChannel(channel);
        }

        int notificationId = (int) System.currentTimeMillis();
        notificationManager.notify(notificationId, builder.build());
    }
}
