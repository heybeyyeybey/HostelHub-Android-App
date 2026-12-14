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
import com.example.hostelhub.models.User;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword, etConfirmPassword, etRoom, etPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        DataManager.getInstance().init(this);

        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.et_register_name);
        etEmail = findViewById(R.id.et_register_email);
        etPassword = findViewById(R.id.et_register_password);
        etConfirmPassword = findViewById(R.id.et_register_confirm_password);
        etRoom = findViewById(R.id.et_register_room);
        etPhone = findViewById(R.id.et_register_phone);
        Button btnRegister = findViewById(R.id.btn_register_submit);
        TextView tvLogin = findViewById(R.id.tv_register_login);

        btnRegister.setOnClickListener(v -> handleRegistration());

        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void handleRegistration() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();
        String room = etRoom.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            etName.setError(getString(R.string.err_empty_field));
            etName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.err_invalid_email));
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password) || password.length() < 6) {
            etPassword.setError(getString(R.string.err_short_password));
            etPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError(getString(R.string.err_passwords_dont_match));
            etConfirmPassword.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(room)) {
            room = "B-302";
        }

        if (TextUtils.isEmpty(phone)) {
            phone = "+1 (555) 000-0000";
        }

        String username = email.contains("@") ? email.split("@")[0] : email;
        User newUser = new User(name, email, username, password, room, "Block B", phone, "Resident Student");

        boolean registered = DataManager.getInstance().registerUser(newUser);
        if (registered) {
            Toast.makeText(this, R.string.msg_register_success, Toast.LENGTH_LONG).show();
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, R.string.err_user_exists, Toast.LENGTH_LONG).show();
        }
    }
}
