package com.example.flashvocab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String[][] words = {
            {"Rizz", "Charm", "He got the rizz."},
            {"Happy", "Feeling joy", "She is happy today."},
            {"Ethereal", "Very delicate", "She looked ethereal."}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText searchBar = findViewById(R.id.searchBar);
        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnLearn = findViewById(R.id.btnLearn);
        Button btnQuiz = findViewById(R.id.btnQuiz);

        btnSearch.setOnClickListener(v -> {

            String input = searchBar.getText().toString();

            for (int i = 0; i < words.length; i++) {

                if (words[i][0].equalsIgnoreCase(input)) {

                    Toast.makeText(this,
                            "Meaning: " + words[i][1] +
                                    "\nExample: " + words[i][2],
                            Toast.LENGTH_LONG).show();
                    return;
                }
            }

            Toast.makeText(this, "Word not found", Toast.LENGTH_SHORT).show();
        });

        btnLearn.setOnClickListener(v ->
                startActivity(new Intent(this, LearnActivity.class)));

        btnQuiz.setOnClickListener(v ->
                startActivity(new Intent(this, GamesActivity.class)));
    }
}