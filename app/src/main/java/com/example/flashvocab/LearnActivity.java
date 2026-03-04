package com.example.flashvocab;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class LearnActivity extends AppCompatActivity {

    int index = 0;

    String[][] words = {
            {"Rizz", "Charm", "He got the rizz."},
            {"Happy", "Feeling joy", "She is happy today."},
            {"Ethereal", "Very delicate", "She looked ethereal."}
    };

    TextView word, meaning, example;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learn);

        word = findViewById(R.id.txtWord);
        meaning = findViewById(R.id.txtMeaning);
        example = findViewById(R.id.txtExample);
        Button next = findViewById(R.id.btnNext);

        showWord();

        next.setOnClickListener(v -> {
            index++;
            if (index >= words.length) index = 0;
            showWord();
        });
    }

    void showWord() {
        word.setText(words[index][0]);
        meaning.setText("Meaning: " + words[index][1]);
        example.setText("Example: " + words[index][2]);
    }
}