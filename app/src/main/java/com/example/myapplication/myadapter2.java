package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.telephony.SmsManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class myadapter2 extends RecyclerView.Adapter<myadapter2.myviewholder> {
    private Context context;
    ArrayList<model1> dataholder;

    public myadapter2(Context context, ArrayList<model1> dataholder) {
        this.context = context;
        this.dataholder = dataholder;
    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.singlerow1, parent, false);
        return new myviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myviewholder holder, int position) {
        holder.dname.setText(dataholder.get(position).getName());
        holder.dcontact.setText(dataholder.get(position).getContact());
        holder.demail.setText(dataholder.get(position).getEmail());

        // Get the phone number from the model
        final String phoneNumber = dataholder.get(position).getContact();

        // Set the "Book Now" button click listener
        holder.booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Send an SMS
                Intent intent = new Intent(context, threewheelerbooking.class);
                context.startActivity(intent);
                sendSMS(phoneNumber, "Your booking has been confirmed.");
            }
        });

        // Set the "Google Map" button click listener
        holder.googlemap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the Google Maps activity or open the location in a maps app
                openGoogleMaps(dataholder.get(position).getLocation());
            }
        });
    }

    @Override
    public int getItemCount() {
        return dataholder.size();
    }

    private void sendSMS(String phoneNumber, String message) {
        SmsManager smsManager = SmsManager.getDefault();
        smsManager.sendTextMessage(phoneNumber, null, message, null, null);
    }

    private void openGoogleMaps(String location) {
        // Use the location data to open Google Maps or another maps app
        // You can implement this as needed.
    }

    class myviewholder extends RecyclerView.ViewHolder {
        TextView dname, dcontact, demail;
        Button booking, googlemap;

        public myviewholder(@NonNull View itemView) {
            super(itemView);
            dname = itemView.findViewById(R.id.displayname1);
            dcontact = itemView.findViewById(R.id.displaycontact1);
            demail = itemView.findViewById(R.id.displayemail1);
            booking = itemView.findViewById(R.id.bookinbtn1);
            googlemap = itemView.findViewById(R.id.googlemap1);
        }
    }
}
