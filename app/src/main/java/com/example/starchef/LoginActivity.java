package com.example.starchef;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            // TEMP: bypass validation (for demo speed)
            Intent i = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(i);

            // IMPORTANT
            finish(); // close login screen
        });

    }
}
