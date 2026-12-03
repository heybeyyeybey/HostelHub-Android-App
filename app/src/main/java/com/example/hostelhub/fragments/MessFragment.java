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
import com.example.hostelhub.adapters.MessAdapter;
import com.example.hostelhub.data.DataManager;

public class MessFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mess, container, false);

        RecyclerView rvMess = view.findViewById(R.id.rv_mess);
        rvMess.setLayoutManager(new LinearLayoutManager(getContext()));
        MessAdapter adapter = new MessAdapter(DataManager.getInstance().getMessItems());
        rvMess.setAdapter(adapter);

        return view;
    }
}
