package com.example.hostelhub.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelhub.R;
import com.example.hostelhub.data.DataManager;

public class ResetPasswordActivity extends AppCompatActivity {

    private EditText etNewPassword;
    private EditText etConfirmPassword;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        userEmail = getIntent().getStringExtra("user_email");

        etNewPassword = findViewById(R.id.et_reset_new_password);
        etConfirmPassword = findViewById(R.id.et_reset_confirm_password);
        Button btnReset = findViewById(R.id.btn_reset_submit);

        btnReset.setOnClickListener(v -> handleResetPassword());
    }

    private void handleResetPassword() {
        String newPassword = etNewPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(newPassword) || newPassword.length() < 6) {
            etNewPassword.setError(getString(R.string.err_short_password));
            etNewPassword.requestFocus();
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            etConfirmPassword.setError(getString(R.string.err_passwords_dont_match));
            etConfirmPassword.requestFocus();
            return;
        }

        if (userEmail == null) {
            userEmail = "student@hostelhub.com";
        }

        boolean reset = DataManager.getInstance().resetPassword(userEmail, newPassword);
        if (reset) {
            Toast.makeText(this, R.string.msg_reset_success, Toast.LENGTH_LONG).show();
            Intent intent = new Intent(ResetPasswordActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, R.string.err_user_not_found, Toast.LENGTH_SHORT).show();
        }
    }
}
