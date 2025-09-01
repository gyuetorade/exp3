package com.example.experiment3;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.atomic.AtomicReference;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        EditText username = findViewById(R.id.username);
        EditText email = findViewById(R.id.email);
        EditText password = findViewById(R.id.password);
        Button register = findViewById(R.id.register);

        Spinner spinner = findViewById(R.id.spinner);
        String[] types = {"Free", "Plus", "Pro"};

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        AtomicReference<Boolean> Email = new AtomicReference<>(getSharedPreferences("Credentials", MODE_PRIVATE).getBoolean("isLogged", false));
        AtomicReference<Boolean> Password = new AtomicReference<>(getSharedPreferences("Credentials", MODE_PRIVATE).getBoolean("isLogged", false));

        register.setOnClickListener(view -> {
            if (!email.getText().toString().contains("@") && !email.getText().toString().contains("."))
            {
                email.setError("Invalid Email");
            } else {
                Email.set(true);
            }
            if (password.length()<6) {
                password.setError("Password must be atleast 6 characters long");
            } else {
                Password.set(true);
            }
            if (username.getText().toString().isEmpty()) {
                username.setError("Username cannot be empty");
            } else {username.setError(null);

            if (Email.get() && Password.get()) {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
                registerUser(username, email, password, spinner);
                Intent intent = new Intent(MainActivity2.this, MainActivity.class);
                startActivity(intent);
            }
        }});
    }
    private void registerUser(EditText username, EditText email, EditText password, Spinner spinner) {
        SharedPreferences sharedPreferences = getSharedPreferences("Credentials", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putString("username", username.getText().toString().trim());
        editor.putString("email", email.getText().toString().trim());
        editor.putString("password", password.getText().toString());
        editor.putString("type", spinner.getSelectedItem().toString());

        editor.apply();
    }
}
