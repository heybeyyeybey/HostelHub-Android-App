package com.example.hostelhub.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelhub.R;
import com.example.hostelhub.adapters.ComplaintAdapter;
import com.example.hostelhub.data.DataManager;
import com.example.hostelhub.models.Complaint;
import com.example.hostelhub.models.User;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ComplaintsFragment extends Fragment implements ComplaintAdapter.OnComplaintActionListener {

    private RecyclerView rvComplaints;
    private TextView tvEmpty;
    private ComplaintAdapter adapter;
    private ArrayList<Complaint> complaintList;

    private static final String[] CATEGORIES = {"Electrical / Maintenance", "Plumbing", "Internet / IT", "Furniture", "Cleaning / Sanitation", "Other"};
    private static final String[] PRIORITIES = {"High", "Medium", "Low"};
    private static final String[] STATUSES = {"Pending", "In Progress", "Resolved"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_complaints, container, false);

        rvComplaints = view.findViewById(R.id.rv_complaints);
        tvEmpty = view.findViewById(R.id.tv_empty_complaints);
        FloatingActionButton fabAdd = view.findViewById(R.id.fab_add_complaint);

        rvComplaints.setLayoutManager(new LinearLayoutManager(getContext()));
        complaintList = DataManager.getInstance().getComplaints();

        adapter = new ComplaintAdapter(complaintList, this);
        rvComplaints.setAdapter(adapter);

        registerForContextMenu(rvComplaints);

        updateEmptyState();

        fabAdd.setOnClickListener(v -> showAddEditComplaintDialog(null));

        return view;
    }

    private void updateEmptyState() {
        if (complaintList == null || complaintList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvComplaints.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvComplaints.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int position = adapter.getContextMenuPosition();
        if (position >= 0 && position < complaintList.size()) {
            Complaint selectedComplaint = complaintList.get(position);
            int itemId = item.getItemId();
            if (itemId == R.id.action_view_complaint) {
                onViewComplaint(selectedComplaint);
                return true;
            } else if (itemId == R.id.action_edit_complaint) {
                onEditComplaint(selectedComplaint);
                return true;
            } else if (itemId == R.id.action_delete_complaint) {
                onDeleteComplaint(selectedComplaint);
                return true;
            }
        }
        return super.onContextItemSelected(item);
    }

    @Override
    public void onViewComplaint(Complaint complaint) {
        if (getContext() == null) return;
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_view_complaint, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        TextView tvTitle = dialogView.findViewById(R.id.tv_view_title);
        TextView tvDesc = dialogView.findViewById(R.id.tv_view_desc);
        TextView tvCategory = dialogView.findViewById(R.id.tv_view_category);
        TextView tvPriority = dialogView.findViewById(R.id.tv_view_priority);
        TextView tvStatus = dialogView.findViewById(R.id.tv_view_status);
        TextView tvStudent = dialogView.findViewById(R.id.tv_view_student);
        TextView tvDate = dialogView.findViewById(R.id.tv_view_date);
        Button btnClose = dialogView.findViewById(R.id.btn_view_close);

        tvTitle.setText(complaint.getTitle());
        tvDesc.setText(complaint.getDescription());
        tvCategory.setText("Category: " + complaint.getCategory());
        tvPriority.setText("Priority: " + complaint.getPriority());
        tvStatus.setText("Status: " + complaint.getStatus());
        tvStudent.setText("Student: " + complaint.getStudentName() + " (Room " + complaint.getRoomNo() + ")");
        tvDate.setText("Reported On: " + complaint.getDate());

        btnClose.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    @Override
    public void onEditComplaint(Complaint complaint) {
        showAddEditComplaintDialog(complaint);
    }

    @Override
    public void onDeleteComplaint(Complaint complaint) {
        if (getContext() == null) return;
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Complaint")
                .setMessage(R.string.confirm_delete)
                .setPositiveButton("Delete", (dialog, which) -> {
                    boolean success = DataManager.getInstance().deleteComplaint(complaint.getId());
                    if (success) {
                        adapter.notifyDataSetChanged();
                        updateEmptyState();
                        Toast.makeText(getContext(), R.string.msg_complaint_deleted, Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showAddEditComplaintDialog(final Complaint existingComplaint) {
        if (getContext() == null) return;
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_edit_complaint, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        TextView tvDialogTitle = dialogView.findViewById(R.id.tv_dialog_title);
        EditText etTitle = dialogView.findViewById(R.id.et_dialog_title);
        EditText etDesc = dialogView.findViewById(R.id.et_dialog_desc);
        Spinner spCategory = dialogView.findViewById(R.id.sp_dialog_category);
        Spinner spPriority = dialogView.findViewById(R.id.sp_dialog_priority);
        Spinner spStatus = dialogView.findViewById(R.id.sp_dialog_status);
        TextView tvLabelStatus = dialogView.findViewById(R.id.tv_label_status);
        Button btnCancel = dialogView.findViewById(R.id.btn_dialog_cancel);
        Button btnSave = dialogView.findViewById(R.id.btn_dialog_save);

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, CATEGORIES);
        spCategory.setAdapter(catAdapter);

        ArrayAdapter<String> prioAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, PRIORITIES);
        spPriority.setAdapter(prioAdapter);

        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, STATUSES);
        spStatus.setAdapter(statusAdapter);

        boolean isEdit = (existingComplaint != null);
        if (isEdit) {
            tvDialogTitle.setText(R.string.title_edit_complaint);
            etTitle.setText(existingComplaint.getTitle());
            etDesc.setText(existingComplaint.getDescription());

            spCategory.setSelection(getArrayIndex(CATEGORIES, existingComplaint.getCategory()));
            spPriority.setSelection(getArrayIndex(PRIORITIES, existingComplaint.getPriority()));
            spStatus.setSelection(getArrayIndex(STATUSES, existingComplaint.getStatus()));
            tvLabelStatus.setVisibility(View.VISIBLE);
            spStatus.setVisibility(View.VISIBLE);
        } else {
            tvDialogTitle.setText(R.string.title_add_complaint);
            tvLabelStatus.setVisibility(View.GONE);
            spStatus.setVisibility(View.GONE);
        }

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();
            String category = spCategory.getSelectedItem().toString();
            String priority = spPriority.getSelectedItem().toString();
            String status = isEdit ? spStatus.getSelectedItem().toString() : "Pending";

            if (TextUtils.isEmpty(title)) {
                etTitle.setError(getString(R.string.err_empty_field));
                etTitle.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(desc)) {
                etDesc.setError(getString(R.string.err_empty_field));
                etDesc.requestFocus();
                return;
            }

            User user = DataManager.getInstance().getCurrentUser();
            String studentName = user != null ? user.getName() : "Student";
            String roomNo = user != null ? user.getRoomNumber() : "B-302";
            String todayDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            if (isEdit) {
                existingComplaint.setTitle(title);
                existingComplaint.setDescription(desc);
                existingComplaint.setCategory(category);
                existingComplaint.setPriority(priority);
                existingComplaint.setStatus(status);

                DataManager.getInstance().updateComplaint(existingComplaint);
                Toast.makeText(getContext(), R.string.msg_complaint_updated, Toast.LENGTH_SHORT).show();
            } else {
                int id = DataManager.getInstance().generateComplaintId();
                Complaint newComplaint = new Complaint(id, title, desc, category, todayDate, status, priority, studentName, roomNo);
                DataManager.getInstance().addComplaint(newComplaint);
                Toast.makeText(getContext(), R.string.msg_complaint_added, Toast.LENGTH_SHORT).show();
            }

            adapter.notifyDataSetChanged();
            updateEmptyState();
            dialog.dismiss();
        });

        dialog.show();
    }

    private int getArrayIndex(String[] array, String value) {
        if (value == null) return 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i].equalsIgnoreCase(value)) return i;
        }
        return 0;
    }
}
