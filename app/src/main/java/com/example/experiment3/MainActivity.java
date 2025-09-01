package com.example.experiment3;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button login = findViewById(R.id.login);
        Button register = findViewById(R.id.register);
        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        ProgressBar loading = findViewById(R.id.loading);

        login.setOnClickListener(v -> {
            String enteredUsername = username.getText().toString().trim();
            String enteredPassword = password.getText().toString();

            boolean IsValid = true;

            if (enteredUsername.isEmpty()) {
                username.setError("Username is Empty");
                IsValid = false;
            } else {
                username.setError(null);
            }

            if (enteredPassword.isEmpty()) {
                password.setError("Password is Empty");
                IsValid = false;
            } else {
                password.setError(null);
            }

            if (IsValid) {
                // Show loading bar
                loading.setVisibility(ProgressBar.VISIBLE);
                login.setEnabled(false);

                // Wait 2 seconds before proceeding
                handler.postDelayed(() -> {
                    loading.setVisibility(ProgressBar.INVISIBLE);
                    login.setEnabled(true);

                    // ✅ Save username & role before going to MainActivity3
                    SharedPreferences sharedPreferences = getSharedPreferences("Credentials", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("username", enteredUsername);
                    editor.putString("type", "Pro"); // You can change "User" to "Admin" or any role
                    editor.apply();

                    Toast.makeText(MainActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, MainActivity3.class);
                    startActivity(intent);
                    finish();
                }, 2000);
            }
        });

        register.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        });
    }
}
