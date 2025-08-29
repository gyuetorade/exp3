package com.example.experiment3;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        TextView username = findViewById(R.id.username);
        TextView role = findViewById(R.id.role);
        Button deleteButton = findViewById(R.id.deleteButton);

        // Retrieve data from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("Credentials", MODE_PRIVATE);
        String savedUsername = sharedPreferences.getString("username", "");
        String savedRole = sharedPreferences.getString("spinner", "");

        // Display the retrieved data
        username.setText(savedUsername);
        role.setText(savedRole);


        deleteButton.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Account")
                    .setMessage("Are you sure you want to delete your account?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.clear();
                        editor.apply();
                        finish();
                        Toast.makeText(MainActivity3.this, "Account Deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();


        });
    }
}