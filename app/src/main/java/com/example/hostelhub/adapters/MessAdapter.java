package com.example.hostelhub.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelhub.R;
import com.example.hostelhub.models.MessItem;

import java.util.List;

public class MessAdapter extends RecyclerView.Adapter<MessAdapter.MessViewHolder> {

    private final List<MessItem> messList;

    public MessAdapter(List<MessItem> messList) {
        this.messList = messList;
    }

    @NonNull
    @Override
    public MessViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mess, parent, false);
        return new MessViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessViewHolder holder, int position) {
        MessItem item = messList.get(position);
        holder.tvDay.setText(item.getDay());
        holder.tvBreakfast.setText(item.getBreakfast());
        holder.tvLunch.setText(item.getLunch());
        holder.tvSnacks.setText(item.getSnacks());
        holder.tvDinner.setText(item.getDinner());
        holder.tvTimings.setText(item.getTimings());
    }

    @Override
    public int getItemCount() {
        return messList != null ? messList.size() : 0;
    }

    public static class MessViewHolder extends RecyclerView.ViewHolder {
        TextView tvDay, tvBreakfast, tvLunch, tvSnacks, tvDinner, tvTimings;

        public MessViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDay = itemView.findViewById(R.id.tv_mess_day);
            tvBreakfast = itemView.findViewById(R.id.tv_mess_breakfast);
            tvLunch = itemView.findViewById(R.id.tv_mess_lunch);
            tvSnacks = itemView.findViewById(R.id.tv_mess_snacks);
            tvDinner = itemView.findViewById(R.id.tv_mess_dinner);
            tvTimings = itemView.findViewById(R.id.tv_mess_timings);
        }
    }
}
