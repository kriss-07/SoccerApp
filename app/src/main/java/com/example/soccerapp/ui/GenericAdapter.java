package com.example.soccerapp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccerapp.model.SoccerEntity;
import java.util.List;

public class GenericAdapter<T extends SoccerEntity> extends RecyclerView.Adapter<GenericAdapter.ViewHolder> {
    private List<T> items;
    private OnItemClickListener<T> listener;

    public interface OnItemClickListener<T> {
        void onItemClick(T item);
    }

    public GenericAdapter(List<T> items, OnItemClickListener<T> listener) {
        this.items = items;
        this.listener = listener;
    }

    public void updateList(List<T> newItems) {
        this.items = newItems;
        notifyDataSetChanged(); // For typical assignment scope this is fine
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Reuse built-in simple list item for minimal footprint
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        T item = items.get(position);
        holder.text1.setText(item.getName());
        holder.text2.setText("ID: " + item.getId());
        
        // Lambda Requirement 4: Click handlers with lambda expression
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView text1;
        public TextView text2;

        public ViewHolder(View view) {
            super(view);
            text1 = view.findViewById(android.R.id.text1);
            text2 = view.findViewById(android.R.id.text2);
        }
    }
}
