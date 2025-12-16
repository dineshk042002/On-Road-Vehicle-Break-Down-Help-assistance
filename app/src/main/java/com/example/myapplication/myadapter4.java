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

public class myadapter4 extends RecyclerView.Adapter<myadapter4.myviewholder> {
    ArrayList<model3> dataholder;
    private Context context;

    public myadapter4(Context context, ArrayList<model3> dataholder) {
        this.dataholder = dataholder;
        this.context = context;
    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.singlerow3, parent, false);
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
            dname = itemView.findViewById(R.id.displayname3);
            dcontact = itemView.findViewById(R.id.displaycontact3);
            demail = itemView.findViewById(R.id.displayemail3);
            booking = (Button) itemView.findViewById(R.id.book3);
            googlemap = (Button) itemView.findViewById(R.id.googlemap3);

            booking.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Otherwheelerbooking.class);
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
}
