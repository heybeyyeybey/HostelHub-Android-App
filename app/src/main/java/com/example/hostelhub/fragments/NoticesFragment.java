package com.example.hostelhub.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelhub.R;
import com.example.hostelhub.adapters.NoticeAdapter;
import com.example.hostelhub.data.DataManager;
import com.example.hostelhub.models.Notice;
import com.example.hostelhub.network.ApiClient;
import com.example.hostelhub.network.NoticeApiResponse;
import com.example.hostelhub.utils.NetworkUtils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NoticesFragment extends Fragment {

    private static final String TAG = "NoticesFragment";
    private NoticeAdapter adapter;
    private ArrayList<Notice> noticeList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notices, container, false);

        RecyclerView rvNotices = view.findViewById(R.id.rv_notices);
        rvNotices.setLayoutManager(new LinearLayoutManager(getContext()));

        noticeList = new ArrayList<>(DataManager.getInstance().getNotices());
        adapter = new NoticeAdapter(noticeList);
        rvNotices.setAdapter(adapter);

        // Fetch Online Notices via REST API if network is available
        fetchOnlineNotices();

        return view;
    }

    private void fetchOnlineNotices() {
        if (getContext() != null && NetworkUtils.isNetworkAvailable(getContext())) {
            ApiClient.getApiService().getOnlineNotices().enqueue(new Callback<List<NoticeApiResponse>>() {
                @Override
                public void onResponse(Call<List<NoticeApiResponse>> call, Response<List<NoticeApiResponse>> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<NoticeApiResponse> apiNotices = response.body();
                        int count = 0;
                        for (NoticeApiResponse apiNotice : apiNotices) {
                            if (count >= 3) break; // add top 3 online notices
                            noticeList.add(0, new Notice(
                                    1000 + apiNotice.getId(),
                                    "[REST API] " + apiNotice.getTitle(),
                                    apiNotice.getBody(),
                                    "Live Online",
                                    "General",
                                    "Hostel Web Service"
                            ));
                            count++;
                        }
                        if (adapter != null) {
                            adapter.notifyDataSetChanged();
                        }
                        if (getContext() != null) {
                            Toast.makeText(getContext(), "Fetched " + count + " online notices via REST API", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Log.e(TAG, "API Error fetching notices: " + response.code());
                    }
                }

                @Override
                public void onFailure(Call<List<NoticeApiResponse>> call, Throwable t) {
                    Log.e(TAG, "Failed to connect to notices REST API: " + t.getMessage());
                }
            });
        }
    }
}
