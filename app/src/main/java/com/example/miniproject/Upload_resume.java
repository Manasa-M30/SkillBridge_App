package com.example.miniproject;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.canvas.parser.PdfTextExtractor;

import java.io.InputStream;

public class Upload_resume extends AppCompatActivity {

    private TextView textViewSelectedFile;
    private Button buttonChooseFile, buttonAnalyzeResume, buttonCancelUpload;
    private Uri pdfUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_resume);



        textViewSelectedFile = findViewById(R.id.textViewSelectedFile);
        buttonChooseFile = findViewById(R.id.buttonChooseFile);
        buttonAnalyzeResume = findViewById(R.id.buttonAnalyzeResume);
        buttonCancelUpload = findViewById(R.id.buttonCancelUpload);

        ActivityResultLauncher<Intent> filePickerLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.StartActivityForResult(),
                        result -> {
                            if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                                pdfUri = result.getData().getData();
                                String fileName = getFileName(pdfUri);
                                textViewSelectedFile.setText("Selected: " + fileName);
                            }
                        });

        buttonChooseFile.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("application/pdf");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            filePickerLauncher.launch(intent);
        });

        buttonAnalyzeResume.setOnClickListener(v -> {
            if (pdfUri != null) {
                Toast.makeText(this, "Analyzing Resume...", Toast.LENGTH_SHORT).show();

                new Thread(() -> {
                    String resumeText = extractTextFromPDF(pdfUri);
                    int score = calculateATSScore(resumeText);

                    runOnUiThread(() -> {
                        Intent intent = new Intent(Upload_resume.this, Resume_score.class);
                        intent.putExtra("RESUME_SCORE", score);
                        startActivity(intent);
                    });
                }).start();

            } else {
                Toast.makeText(this, "Please select a PDF first", Toast.LENGTH_SHORT).show();
            }
        });


        buttonCancelUpload.setOnClickListener(v -> {
            pdfUri = null;
            textViewSelectedFile.setText("No file selected");
            Toast.makeText(this, "Upload canceled", Toast.LENGTH_SHORT).show();
        });
    }


    private String getFileName(Uri uri) {
        String result = "Resume.pdf";
        if (uri.getScheme().equals("content")) {
            Cursor cursor = getContentResolver().query(uri, null, null, null, null);
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    int index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                    if (index != -1) {
                        result = cursor.getString(index);
                    }
                }
            } finally {
                if (cursor != null) cursor.close();
            }
        }
        return result;
    }


    private String extractTextFromPDF(Uri uri) {
        StringBuilder text = new StringBuilder();

        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) return "";

            PdfReader reader = new PdfReader(inputStream);
            PdfDocument pdfDoc = new PdfDocument(reader);

            for (int i = 1; i <= pdfDoc.getNumberOfPages(); i++) {
                text.append(PdfTextExtractor.getTextFromPage(pdfDoc.getPage(i)));
            }

            pdfDoc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return text.toString().toLowerCase();
    }

    private int calculateATSScore(String text) {
        int score = 0;


        if (text.contains("education")) score += 10;
        if (text.contains("experience")) score += 10;
        if (text.contains("skills")) score += 10;


        String[] keywords = {
                "java", "python", "android", "sql",
                "machine learning", "data analysis", "react"
        };

        int matches = 0;
        for (String word : keywords) {
            if (text.contains(word)) matches++;
        }
        score += matches * 5;


        if (text.length() > 1000) score += 10;


        if (text.contains("@")) score += 5;
        if (text.matches(".*\\d{10}.*")) score += 5;


        String[] actions = {"developed", "built", "designed", "implemented"};
        for (String action : actions) {
            if (text.contains(action)) score += 2;
        }

        return Math.min(score, 100);
    }
}