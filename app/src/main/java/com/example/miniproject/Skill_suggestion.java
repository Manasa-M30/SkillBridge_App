
package com.example.miniproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Skill_suggestion extends AppCompatActivity {

    TextView textViewSelectedField;
    TextView s1, s2, s3, s4, s5, s6, s7;
    Button buttonFeedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skill_suggestion);

        textViewSelectedField = findViewById(R.id.textViewSelectedField);

        s1 = findViewById(R.id.textSuggestion1);
        s2 = findViewById(R.id.textSuggestion2);
        s3 = findViewById(R.id.textSuggestion3);
        s4 = findViewById(R.id.textSuggestion4);
        s5 = findViewById(R.id.textSuggestion5);
        s6 = findViewById(R.id.textSuggestion6);
        s7 = findViewById(R.id.textSuggestion7);

        buttonFeedback = findViewById(R.id.buttonFeedback);

        String field = getIntent().getStringExtra("SELECTED_FIELD");
        if (field == null) field = "Software Development";

        textViewSelectedField.setText("Field: " + field);

        updateSuggestions(field);

        buttonFeedback.setOnClickListener(v -> {
            startActivity(new Intent(Skill_suggestion.this, Feedback.class));
        });
    }

    private void updateSuggestions(String field) {

        if (field.equals("Software Development")) {
            s1.setText("• Learn Java/Python deeply");
            s2.setText("• Practice DSA regularly");
            s3.setText("• Build real-world projects");
            s4.setText("• Use Git & GitHub");
            s5.setText("• Learn System Design basics");
            s6.setText("• Contribute to open source");
            s7.setText("• Prepare for coding interviews");

        } else if (field.equals("Data Science")) {
            s1.setText("• Learn Python & Pandas");
            s2.setText("• Master Data Visualization");
            s3.setText("• Work on datasets");
            s4.setText("• Learn ML algorithms");
            s5.setText("• Use Jupyter Notebook");
            s6.setText("• Practice SQL");
            s7.setText("• Build ML projects");

        } else if (field.equals("UI/UX Design")) {
            s1.setText("• Learn Figma");
            s2.setText("• Study UX principles");
            s3.setText("• Create wireframes");
            s4.setText("• Build case studies");
            s5.setText("• Learn color theory");
            s6.setText("• Practice prototyping");
            s7.setText("• Build portfolio");

        } else {
            s1.setText("• Learn fundamentals");
            s2.setText("• Build projects");
            s3.setText("• Take online courses");
            s4.setText("• Practice daily");
            s5.setText("• Join communities");
            s6.setText("• Improve soft skills");
            s7.setText("• Stay consistent");
        }
    }
}