package com.example.miniproject;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText editEmail, editPassword;
    Button buttonLogin;

    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editEmail = findViewById(R.id.editTextEmail);
        editPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);

        db = openOrCreateDatabase("UserDB", MODE_PRIVATE, null);

        buttonLogin.setOnClickListener(v -> {

            String email = editEmail.getText().toString();
            String password = editPassword.getText().toString();

            Cursor c = db.rawQuery("SELECT * FROM users WHERE email='" + email + "' AND password='" + password + "'", null);

            if (c.moveToFirst()) {

                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                Intent i = new Intent(this, ProfileActivity.class);
                i.putExtra("email", email);
                startActivity(i);
                finish();

            } else {

                Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
            }

        });
    }
}
