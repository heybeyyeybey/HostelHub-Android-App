package com.example.hostelhub.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelhub.R;
import com.example.hostelhub.data.DataManager;

public class SplashActivity extends AppCompatActivity {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        DataManager.getInstance().init(this);

        setContentView(R.layout.activity_splash);

        Button btnStart = findViewById(R.id.btn_splash_start);

        runnable = this::navigateToNextScreen;

        // Auto-navigate after 2.5 seconds
        handler.postDelayed(runnable, 2500);

        btnStart.setOnClickListener(v -> {
            handler.removeCallbacks(runnable);
            navigateToNextScreen();
        });
    }

    private void navigateToNextScreen() {
        Intent intent;
        if (DataManager.getInstance().getSessionManager() != null &&
            DataManager.getInstance().getSessionManager().isLoggedIn()) {
            intent = new Intent(SplashActivity.this, MainActivity.class);
        } else {
            intent = new Intent(SplashActivity.this, LoginActivity.class);
        }
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
