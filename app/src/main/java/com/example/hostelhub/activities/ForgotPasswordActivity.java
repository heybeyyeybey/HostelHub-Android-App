package com.example.hostelhub.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelhub.R;
import com.example.hostelhub.data.DataManager;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etEmail = findViewById(R.id.et_forgot_email);
        Button btnSend = findViewById(R.id.btn_forgot_send);
        TextView tvBackLogin = findViewById(R.id.tv_forgot_back_login);

        btnSend.setOnClickListener(v -> handleForgot());

        tvBackLogin.setOnClickListener(v -> finish());
    }

    private void handleForgot() {
        String email = etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.err_invalid_email));
            etEmail.requestFocus();
            return;
        }

        boolean exists = DataManager.getInstance().checkUserExists(email);
        if (exists) {
            Toast.makeText(this, "Verification code sent to " + email, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
            intent.putExtra("user_email", email);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, R.string.err_user_not_found, Toast.LENGTH_LONG).show();
        }
    }
}
