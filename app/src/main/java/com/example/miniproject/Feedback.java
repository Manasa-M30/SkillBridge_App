package com.example.miniproject;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Feedback extends AppCompatActivity {

    EditText editFeedback;
    RatingBar ratingBar;
    Button buttonSubmitFeedback;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        editFeedback = findViewById(R.id.editFeedback);
        ratingBar = findViewById(R.id.ratingBar);
        buttonSubmitFeedback = findViewById(R.id.buttonSubmitFeedback);

        db = openOrCreateDatabase("UserDB", MODE_PRIVATE, null);

        db.execSQL("CREATE TABLE IF NOT EXISTS feedback(stars FLOAT, msg VARCHAR);");

        buttonSubmitFeedback.setOnClickListener(v -> {
            float stars = ratingBar.getRating();
            String message = editFeedback.getText().toString().trim();

            if (stars == 0) {
                Toast.makeText(this, "Please give a star rating", Toast.LENGTH_SHORT).show();
            } else if (message.isEmpty()) {
                Toast.makeText(this, "Please write a suggestion", Toast.LENGTH_SHORT).show();
            } else {
                // Insert feedback into DB
                db.execSQL("INSERT INTO feedback VALUES(" + stars + ", '" + message + "');");

                Toast.makeText(this, "Thank you! Feedback saved.", Toast.LENGTH_LONG).show();

                new Handler().postDelayed(() -> {
                    Intent intent = new Intent(Feedback.this, WelcomeActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                }, 1500);
            }
        });
    }
}