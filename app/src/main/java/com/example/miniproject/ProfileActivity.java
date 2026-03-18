package com.example.miniproject;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView textName, textEmail, textPhone;
    Button buttonUploadResume;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        textName = findViewById(R.id.textName);
        textEmail = findViewById(R.id.textEmail);
        textPhone = findViewById(R.id.textPhone);
        buttonUploadResume = findViewById(R.id.buttonUploadResume);

        try {
            db = openOrCreateDatabase("UserDB", MODE_PRIVATE, null);
            String email = getIntent().getStringExtra("email");

            if (email != null) {
                Cursor c = db.rawQuery("SELECT * FROM users WHERE email='" + email + "'", null);

                if (c.moveToFirst()) {
                    textName.setText("Name : " + c.getString(0));
                    textEmail.setText("Email : " + c.getString(1));
                    textPhone.setText("Phone : " + c.getString(2));
                }
                c.close();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Database error", Toast.LENGTH_SHORT).show();
        }

        buttonUploadResume.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, Upload_resume.class);
            startActivity(intent);
        });
    }
}