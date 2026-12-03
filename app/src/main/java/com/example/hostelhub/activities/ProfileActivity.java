package com.example.hostelhub.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.hostelhub.R;
import com.example.hostelhub.data.DataManager;
import com.example.hostelhub.models.User;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Toolbar toolbar = findViewById(R.id.toolbar_profile);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        toolbar.setNavigationOnClickListener(v -> finish());

        TextView tvName = findViewById(R.id.tv_profile_name);
        TextView tvRole = findViewById(R.id.tv_profile_role);
        TextView tvEmail = findViewById(R.id.tv_profile_email);
        TextView tvRoom = findViewById(R.id.tv_profile_room);
        TextView tvPhone = findViewById(R.id.tv_profile_phone);
        Button btnLogout = findViewById(R.id.btn_profile_logout);

        User user = DataManager.getInstance().getCurrentUser();
        if (user != null) {
            tvName.setText(user.getName());
            tvRole.setText(user.getRole());
            tvEmail.setText(user.getEmail());
            tvRoom.setText("Room " + user.getRoomNumber() + " (" + user.getBlock() + ")");
            tvPhone.setText(user.getPhone());
        }

        btnLogout.setOnClickListener(v -> {
            DataManager.getInstance().logout();
            Toast.makeText(ProfileActivity.this, R.string.msg_logout_success, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
