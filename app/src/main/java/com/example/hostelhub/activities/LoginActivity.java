package com.example.hostelhub.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hostelhub.R;
import com.example.hostelhub.data.DataManager;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmailUsername;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        DataManager.getInstance().init(this);

        setContentView(R.layout.activity_login);

        etEmailUsername = findViewById(R.id.et_login_email);
        etPassword = findViewById(R.id.et_login_password);
        Button btnLogin = findViewById(R.id.btn_login);
        TextView tvForgotPassword = findViewById(R.id.tv_login_forgot_password);
        TextView tvRegister = findViewById(R.id.tv_login_register);

        btnLogin.setOnClickListener(v -> handleLogin());

        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void handleLogin() {
        String inputStr = etEmailUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(inputStr)) {
            etEmailUsername.setError(getString(R.string.err_empty_field));
            etEmailUsername.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError(getString(R.string.err_empty_field));
            etPassword.requestFocus();
            return;
        }

        boolean success = DataManager.getInstance().validateUser(inputStr, password);
        if (success) {
            Toast.makeText(this, R.string.msg_login_success, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, R.string.err_invalid_credentials, Toast.LENGTH_LONG).show();
        }
    }
}
