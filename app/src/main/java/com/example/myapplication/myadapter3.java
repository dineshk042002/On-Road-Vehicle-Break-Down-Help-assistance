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

public class myadapter3 extends RecyclerView.Adapter<myadapter3.myviewholder> {
    private Context context;
    ArrayList<model2> dataholder;

    public myadapter3(Context context, ArrayList<model2> dataholder) {
        this.context = context;
        this.dataholder = dataholder;
    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.singlerow2, parent, false);
        return new myviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myviewholder holder, int position) {
        holder.dname.setText(dataholder.get(position).getName());
        holder.dcontact.setText(dataholder.get(position).getContact());
        holder.demail.setText(dataholder.get(position).getEmail());
    }

    @Override
    public int getItemCount() {
        return dataholder.size();
    }

    class myviewholder extends RecyclerView.ViewHolder {
        TextView dname, dcontact, demail;
        Button booking, googlemap;

        public myviewholder(@NonNull View itemView) {
            super(itemView);
            dname = (TextView) itemView.findViewById(R.id.displayname2);
            dcontact = (TextView) itemView.findViewById(R.id.displaycontact2);
            demail = (TextView) itemView.findViewById(R.id.displayemail2);
            booking = (Button) itemView.findViewById(R.id.bookinbtn2);
            googlemap = (Button) itemView.findViewById(R.id.googlemap2);

            booking.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Send an SMS
                    sendSMS(dataholder.get(getAdapterPosition()).getContact(), "Your booking has been confirmed.");

                    // Move to the fourwheelerbooking page
                    Intent intent = new Intent(context, fourwheelerbooking.class);
                    context.startActivity(intent);
                }
            });

            googlemap.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, googlemap.class);
                    context.startActivity(intent);
                }
            });
        }
    }

    private void sendSMS(String phoneNumber, String message) {
        SmsManager smsManager = SmsManager.getDefault();
        smsManager.sendTextMessage(phoneNumber, null, message, null, null);
    }
}
