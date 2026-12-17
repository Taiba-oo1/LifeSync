
package com.example.lifesync;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class ForgotPasswordActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        EditText emailInput = findViewById(R.id.recoveryEmail);
        Button recoverButton = findViewById(R.id.recoverButton);
        TextView backLink = findViewById(R.id.forgotBackLogin);

        recoverButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();

            if (email.isEmpty()) {
                emailInput.setError("Enter your email");
                return;
            }

            SharedPreferences preferences =
                    getSharedPreferences("DayoraAuth", MODE_PRIVATE);

            String savedEmail = preferences.getString("email", "");

            if (email.equals(savedEmail) && !savedEmail.isEmpty()) {
                Intent intent = new Intent(this, ResetPasswordActivity.class);
                intent.putExtra("email", email);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Email not registered",
                        Toast.LENGTH_SHORT).show();
            }
        });

        backLink.setOnClickListener(v -> finish());
    }
}
