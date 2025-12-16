package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> implements Filterable {
    Context context;
    ArrayList<Details> list;
    ArrayList<Details> newArraylist;

    public MyAdapter(Context context, ArrayList<Details> list) {
        this.context = context;
        this.list = list;
        this.newArraylist = new ArrayList<>(newArraylist);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.userentry,parent,false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Details details = list.get(position);
        holder.name.setText(details.getName());
        holder.email.setText(details.getName());
        holder.phone.setText(details.getName());
    }

    @Override
    public int getItemCount() {

        return list.size();
    }

    @Override
    public Filter getFilter() {
        return newFilter;
    }
    private final Filter newFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            ArrayList<Details> filterNewList = new ArrayList<>();
            if (constraint == null || constraint.length() ==0) {
                filterNewList.addAll(newArraylist);
            }else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for ( Details details:newArraylist){
                    if (Details.heading.toLowerCase().contains(filterPattern))
                        filterNewList.add(details);
                }

            }
            FilterResults results = new FilterResults();
            results.values = filterNewList;
            results.count = filterNewList.size();
            return results;

        }


        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            newArraylist.clear();
            newArraylist.addAll((ArrayList)results.values);
            notifyDataSetChanged();

        }
    };

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView name,email,phone;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.textname);
            email=itemView.findViewById(R.id.edtemail);
            phone=itemView.findViewById(R.id.textphone);
        }
    }
}
