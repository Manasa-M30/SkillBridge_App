package com.example.miniproject; // Replace with your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Resume_score extends AppCompatActivity {

    private TextView textViewScore, textSuggestion1, textSuggestion2, textSuggestion3;
    private ProgressBar progressBarScore;
    private Button buttonImproveSkills;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume_score);

        textViewScore = findViewById(R.id.textViewScore);
        progressBarScore = findViewById(R.id.progressBarScore);
        buttonImproveSkills = findViewById(R.id.buttonImproveSkills);
        textSuggestion1 = findViewById(R.id.textSuggestion1);
        textSuggestion2 = findViewById(R.id.textSuggestion2);
        textSuggestion3 = findViewById(R.id.textSuggestion3);

        int score = getIntent().getIntExtra("RESUME_SCORE", 75);

        displayResults(score);

        buttonImproveSkills.setOnClickListener(v -> {
            Intent intent = new Intent(Resume_score.this, com.example.miniproject.Field_selection.class);
            startActivity(intent);
        });
    }

    private void displayResults(int score) {
        // Update the Text and ProgressBar
        textViewScore.setText(score + " / 100");
        progressBarScore.setProgress(score);

        // Logic to dynamically change suggestions based on score
        if (score < 50) {
            textSuggestion1.setText("• Focus on fundamental core concepts");
            textSuggestion2.setText("• Add a clear professional summary");
            textSuggestion3.setText("• Use standard formatting for ATS");

        } else if (score >= 90) {
            textSuggestion1.setText("• Your resume is excellent!");
            textSuggestion2.setText("• Consider adding a portfolio link");
            textSuggestion3.setText("• Ready for high-tier applications");

        } else {
            textSuggestion1.setText("• Improve keyword optimization");
            textSuggestion2.setText("• Add measurable achievements");
            textSuggestion3.setText("• Tailor resume for job roles");
        }
    }
}