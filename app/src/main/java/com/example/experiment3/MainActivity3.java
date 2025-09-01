package com.example.experiment3;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    private TextView usernameText, roleText, ratingValue;
    private RatingBar ratingBar;
    private Button deleteButton, sButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        // Initialize views
        usernameText = findViewById(R.id.username);
        roleText = findViewById(R.id.role);
        ratingValue = findViewById(R.id.ratingValue);
        ratingBar = findViewById(R.id.ratingBar);
        deleteButton = findViewById(R.id.deleteButton);
        sButton = findViewById(R.id.sButton);

        // Load data from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("Credentials", MODE_PRIVATE);
        String savedUsername = sharedPreferences.getString("username", "No Username Found");
        String savedRole = sharedPreferences.getString("type", "No Role Found");

        // Display saved username and role
        usernameText.setText("Username: " + savedUsername);
        roleText.setText("Role: " + savedRole);

        // RatingBar logic
        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            ratingValue.setText("Rating: " + rating);
        });

        // Go to settings screen
        sButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
            startActivity(intent);
        });

        // Delete account
        deleteButton.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Account")
                    .setMessage("Are you sure you want to delete your account?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.clear();
                        editor.apply();
                        Toast.makeText(this, "Account Deleted", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(MainActivity3.this, MainActivity.class));
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }
}
