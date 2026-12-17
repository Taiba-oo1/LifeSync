
package com.example.lifesync;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class DashboardActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Button tasksCard = findViewById(R.id.tasksCard);
        Button habitsCard = findViewById(R.id.habitsCard);
        Button goalsCard = findViewById(R.id.goalsCard);
        Button profileCard = findViewById(R.id.profileCard);

        tasksCard.setOnClickListener(v -> openMain("Tasks"));
        habitsCard.setOnClickListener(v -> openMain("Habits"));
        goalsCard.setOnClickListener(v -> openMain("Goals"));

        profileCard.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void openMain(String section) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("section", section);
        startActivity(intent);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}
