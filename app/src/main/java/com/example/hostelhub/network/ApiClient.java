package com.example.hostelhub.network;

import android.content.Context;
import android.util.Log;

import com.example.hostelhub.data.DatabaseHelper;
import com.example.hostelhub.models.Complaint;
import com.example.hostelhub.utils.NetworkUtils;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String TAG = "ApiClient";
    public static String BASE_URL = "https://jsonplaceholder.typicode.com/";

    private static Retrofit retrofit = null;

    public static ApiService getApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiService.class);
    }

    public static void setBaseUrl(String newUrl) {
        if (newUrl != null && !newUrl.trim().isEmpty()) {
            if (!newUrl.endsWith("/")) {
                newUrl += "/";
            }
            BASE_URL = newUrl;
            retrofit = null; // Rebuild retrofit with new URL
        }
    }

    public static void syncOfflineComplaints(Context context) {
        if (!NetworkUtils.isNetworkAvailable(context)) {
            Log.d(TAG, "No internet connection. Offline complaints retained in SQLite.");
            return;
        }

        DatabaseHelper dbHelper = new DatabaseHelper(context);
        ArrayList<Complaint> unsyncedList = dbHelper.getUnsyncedComplaints();

        if (unsyncedList.isEmpty()) {
            Log.d(TAG, "No unsynced complaints found in SQLite.");
            return;
        }

        ApiService apiService = getApiService();
        for (Complaint complaint : unsyncedList) {
            ComplaintApiRequest request = new ComplaintApiRequest(
                    complaint.getTitle(),
                    complaint.getDescription(),
                    complaint.getId(),
                    complaint.getCategory(),
                    complaint.getPriority()
            );

            apiService.postComplaint(request).enqueue(new Callback<ComplaintApiResponse>() {
                @Override
                public void onResponse(Call<ComplaintApiResponse> call, Response<ComplaintApiResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        dbHelper.markSynced(complaint.getId());
                        Log.d(TAG, "Successfully synced complaint #" + complaint.getId() + " to online API.");
                    } else {
                        Log.e(TAG, "Server returned error for complaint #" + complaint.getId() + ": " + response.code());
                    }
                }

                @Override
                public void onFailure(Call<ComplaintApiResponse> call, Throwable t) {
                    Log.e(TAG, "Network failure syncing complaint #" + complaint.getId() + ": " + t.getMessage());
                }
            });
        }
    }
}
