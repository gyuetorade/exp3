package com.example.experiment3;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button login = findViewById(R.id.login);
        Button register = findViewById(R.id.register);
        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);

        login.setOnClickListener(v -> {
            String enteredUsername = username.getText().toString().trim();
            String enteredPassword = password.getText().toString();

            boolean IsValid = true;

            if (enteredUsername.isEmpty()) {
                username.setError("Username is Empty");
                IsValid = false;
            } else

            if (enteredPassword.isEmpty()) {
                password.setError("Password is Empty");
                IsValid = false;
            } else {
                password.setError(null);
            }

            if (IsValid) {
                SharedPreferences sharedPreferences = getSharedPreferences("Credentials", MODE_PRIVATE);
                String storedUsername = sharedPreferences.getString("username", "");
                String storedPassword = sharedPreferences.getString("password", "");

                if (enteredUsername.equals(storedUsername) && enteredPassword.equals(storedPassword)) {
                    Toast.makeText(MainActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(MainActivity.this, MainActivity3.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Invalid username or password.", Toast.LENGTH_LONG).show();
                }
            }
        });

        register.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        });
    }
}
