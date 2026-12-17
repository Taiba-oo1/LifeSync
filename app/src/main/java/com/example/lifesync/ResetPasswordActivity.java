
package com.example.lifesync;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ResetPasswordActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        EditText newPassword = findViewById(R.id.newPassword);
        EditText confirmPassword = findViewById(R.id.resetConfirmPassword);
        Button resetButton = findViewById(R.id.resetButton);

        resetButton.setOnClickListener(v -> {
            String password = newPassword.getText().toString();
            String confirm = confirmPassword.getText().toString();

            if (password.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Fill both password fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6) {
                newPassword.setError("At least 6 characters required");
                return;
            }

            if (!password.equals(confirm)) {
                confirmPassword.setError("Passwords do not match");
                return;
            }

            String email = getIntent().getStringExtra("email");

            SharedPreferences preferences =
                    getSharedPreferences("DayoraAuth", MODE_PRIVATE);

            preferences.edit().putString("password", password).apply();

            Toast.makeText(this, "Password updated. Please login.",
                    Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
