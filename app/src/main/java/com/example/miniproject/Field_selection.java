package com.example.miniproject; // Replace with your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Field_selection extends AppCompatActivity {

    private RadioGroup radioGroupFields;
    private Button buttonShowSkills;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_field_selection);

        radioGroupFields = findViewById(R.id.radioGroupFields);
        buttonShowSkills = findViewById(R.id.buttonShowSkills);

        buttonShowSkills.setOnClickListener(v -> {
            int selectedId = radioGroupFields.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select a career field", Toast.LENGTH_SHORT).show();
            } else {
                RadioButton selectedRadioButton = findViewById(selectedId);
                String selectedField = selectedRadioButton.getText().toString();

                Toast.makeText(this, "Selected: " + selectedField, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(Field_selection.this, Skill_suggestion.class);
                intent.putExtra("SELECTED_FIELD", selectedField);
                startActivity(intent);
            }
        });

    }
}