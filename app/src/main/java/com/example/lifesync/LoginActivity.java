
package com.example.lifesync;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends Activity {

    EditText emailInput, passwordInput;
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferences = getSharedPreferences("DayoraAuth", MODE_PRIVATE);

        emailInput = findViewById(R.id.loginEmail);
        passwordInput = findViewById(R.id.loginPassword);

        Button loginButton = findViewById(R.id.loginButton);
        TextView registerLink = findViewById(R.id.registerLink);
        TextView forgotLink = findViewById(R.id.forgotLink);

        loginButton.setOnClickListener(v -> loginUser());

        registerLink.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        forgotLink.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }

    private void loginUser() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError("Enter a valid email");
            return;
        }

        String savedEmail = preferences.getString("email", "");
        String savedPassword = preferences.getString("password", "");

        if (email.equals(savedEmail) && password.equals(savedPassword)
                && !savedEmail.isEmpty()) {

            preferences.edit().putBoolean("loggedIn", true).apply();

            startActivity(new Intent(this, DashboardActivity.class));
            finish();

        } else {
            Toast.makeText(this, "Invalid email or password",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
