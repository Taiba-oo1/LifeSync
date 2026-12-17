
package com.example.lifesync;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ProfileActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        SharedPreferences preferences =
                getSharedPreferences("DayoraAuth", MODE_PRIVATE);

        TextView profileName = findViewById(R.id.profileName);
        TextView profileEmail = findViewById(R.id.profileEmail);
        Button logoutButton = findViewById(R.id.logoutButton);

        profileName.setText(preferences.getString("name", "User"));
        profileEmail.setText(preferences.getString("email", ""));

        logoutButton.setOnClickListener(v -> {
            preferences.edit().putBoolean("loggedIn", false).apply();

            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
