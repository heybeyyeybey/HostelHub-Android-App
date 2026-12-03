package com.example.hostelhub.adapters;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelhub.R;
import com.example.hostelhub.models.Complaint;

import java.util.List;
import java.util.Locale;

public class ComplaintAdapter extends RecyclerView.Adapter<ComplaintAdapter.ComplaintViewHolder> {

    public interface OnComplaintActionListener {
        void onViewComplaint(Complaint complaint);
        void onEditComplaint(Complaint complaint);
        void onDeleteComplaint(Complaint complaint);
    }

    private final List<Complaint> complaintList;
    private final OnComplaintActionListener listener;
    private int contextMenuPosition = -1;

    public ComplaintAdapter(List<Complaint> complaintList, OnComplaintActionListener listener) {
        this.complaintList = complaintList;
        this.listener = listener;
    }

    public int getContextMenuPosition() {
        return contextMenuPosition;
    }

    @NonNull
    @Override
    public ComplaintViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_complaint, parent, false);
        return new ComplaintViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComplaintViewHolder holder, int position) {
        Complaint complaint = complaintList.get(position);
        Context context = holder.itemView.getContext();

        holder.tvTitle.setText(complaint.getTitle());
        holder.tvDesc.setText(complaint.getDescription());
        String infoText = String.format(Locale.getDefault(), "Cat: %s | Room: %s", complaint.getCategory(), complaint.getRoomNo());
        holder.tvCategory.setText(infoText);
        holder.tvDate.setText(complaint.getDate());
        holder.tvStatus.setText(complaint.getStatus());
        holder.tvPriority.setText(complaint.getPriority());

        // Status Badge Styling
        if ("Resolved".equalsIgnoreCase(complaint.getStatus())) {
            holder.tvStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.bg_badge_resolved));
            holder.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.status_resolved));
        } else if ("In Progress".equalsIgnoreCase(complaint.getStatus())) {
            holder.tvStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.bg_badge_in_progress));
            holder.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.status_in_progress));
        } else {
            holder.tvStatus.setBackground(ContextCompat.getDrawable(context, R.drawable.bg_badge_pending));
            holder.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.status_pending));
        }

        // Click on Item
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onViewComplaint(complaint);
            }
        });

        // Long Click for Context Menu
        holder.itemView.setOnLongClickListener(v -> {
            contextMenuPosition = holder.getBindingAdapterPosition();
            return false; // let ContextMenu handle it
        });

        // 3-Dot Popup Menu Button Click
        holder.btnOptions.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, holder.btnOptions);
            popup.inflate(R.menu.complaint_popup_menu);
            popup.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.action_view_complaint) {
                    if (listener != null) listener.onViewComplaint(complaint);
                    return true;
                } else if (itemId == R.id.action_edit_complaint) {
                    if (listener != null) listener.onEditComplaint(complaint);
                    return true;
                } else if (itemId == R.id.action_delete_complaint) {
                    if (listener != null) listener.onDeleteComplaint(complaint);
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return complaintList != null ? complaintList.size() : 0;
    }

    public static class ComplaintViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        TextView tvTitle, tvDesc, tvCategory, tvDate, tvStatus, tvPriority;
        ImageButton btnOptions;

        public ComplaintViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_complaint_title);
            tvDesc = itemView.findViewById(R.id.tv_complaint_desc);
            tvCategory = itemView.findViewById(R.id.tv_complaint_category);
            tvDate = itemView.findViewById(R.id.tv_complaint_date);
            tvStatus = itemView.findViewById(R.id.tv_complaint_status);
            tvPriority = itemView.findViewById(R.id.tv_complaint_priority);
            btnOptions = itemView.findViewById(R.id.btn_complaint_options);

            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            menu.setHeaderTitle("Complaint Options");
            int pos = getBindingAdapterPosition();
            menu.add(pos, R.id.action_view_complaint, 0, R.string.menu_view);
            menu.add(pos, R.id.action_edit_complaint, 1, R.string.menu_edit);
            menu.add(pos, R.id.action_delete_complaint, 2, R.string.menu_delete);
        }
    }
}
