package com.example.hostelhub.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelhub.R;
import com.example.hostelhub.adapters.NoticeAdapter;
import com.example.hostelhub.data.DataManager;

public class NoticesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notices, container, false);

        RecyclerView rvNotices = view.findViewById(R.id.rv_notices);
        rvNotices.setLayoutManager(new LinearLayoutManager(getContext()));
        NoticeAdapter adapter = new NoticeAdapter(DataManager.getInstance().getNotices());
        rvNotices.setAdapter(adapter);

        return view;
    }
}
