package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class fourwheelermyadapter extends RecyclerView.Adapter<fourwheelermyadapter.myviewholder> {
    ArrayList<fourwheelermodel> dataholder;

    public fourwheelermyadapter(ArrayList<fourwheelermodel> dataholder) {
        this.dataholder = dataholder;
    }

    @NonNull
    @Override
    public myviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.fourwheelersinglerow, parent, false);
        return new myviewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myviewholder holder, int position) {
        holder.dname.setText(dataholder.get(position).getName());
        holder.dcontact.setText(dataholder.get(position).getContact());
        holder.demail.setText(dataholder.get(position).getEmail());
        holder.daddress.setText(dataholder.get(position).getAddress());
        holder.dcountry.setText(dataholder.get(position).getCountry());
    }

    @Override
    public int getItemCount() {
        return dataholder.size();
    }

    class myviewholder extends RecyclerView.ViewHolder {
        TextView dname, dcontact, demail, daddress, dcountry;

        public myviewholder(@NonNull View itemView) {
            super(itemView);
            dname = itemView.findViewById(R.id.displayname);
            dcontact = itemView.findViewById(R.id.displaycontact);
            demail = itemView.findViewById(R.id.displayemail);
            daddress = itemView.findViewById(R.id.displayaddress);
            dcountry = itemView.findViewById(R.id.displaycountry);
        }
    }
}
