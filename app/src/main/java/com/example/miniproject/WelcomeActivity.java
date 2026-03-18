package com.example.miniproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    Button buttonRegister, buttonLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        buttonRegister = findViewById(R.id.buttonRegister);
        buttonLogin = findViewById(R.id.buttonLogin);



        buttonRegister.setOnClickListener(v -> {

            Intent intent = new Intent(WelcomeActivity.this,
                    register.class);

            startActivity(intent);
        });



        buttonLogin.setOnClickListener(v -> {

            Intent intent = new Intent(WelcomeActivity.this,
                    LoginActivity.class);

            startActivity(intent);
        });
    }
}
