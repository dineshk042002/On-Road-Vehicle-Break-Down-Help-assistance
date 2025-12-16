package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class myadapter1 extends RecyclerView.Adapter<myadapter1.myviewholder> {

    private Context context;
    ArrayList<model> dataholder;

    public myadapter1(Context context, ArrayList<model> dataholder) {
        this.context = context;
        this.dataholder = dataholder;
    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.singlerow, parent, false);
        return new myviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myviewholder holder, int position) {
        holder.dname.setText(dataholder.get(position).getName());
        holder.dcontact.setText(dataholder.get(position).getContact());
        holder.demail.setText(dataholder.get(position).getEmail());
        final String contact = dataholder.get(position).getContact();

        holder.booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent bookingIntent = new Intent(context, UserBooking.class);
                bookingIntent.putExtra("contact", contact); // Pass the contact to UserBooking
                context.startActivity(bookingIntent);
            }
        });

        holder.googlemap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, googlemap.class);
                context.startActivity(intent);
            }
        });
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
            dname = itemView.findViewById(R.id.displayname);
            dcontact = itemView.findViewById(R.id.displaycontact);
            demail = itemView.findViewById(R.id.displayemail);
            booking = itemView.findViewById(R.id.bookinbtn);
            googlemap = itemView.findViewById(R.id.googlemap);
        }
    }
}
