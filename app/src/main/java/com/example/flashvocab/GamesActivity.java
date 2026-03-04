package com.example.flashvocab;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class GamesActivity extends AppCompatActivity {

    String[][] words = {
            {"Rizz", "Charm"},
            {"Happy", "Joyful"},
            {"Ethereal", "Delicate"}
    };

    Random random = new Random();
    TextView quizWord;
    Button[] buttons = new Button[4];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_games);

        quizWord = findViewById(R.id.txtQuizWord);
        buttons[0] = findViewById(R.id.opt1);
        buttons[1] = findViewById(R.id.opt2);
        buttons[2] = findViewById(R.id.opt3);
        buttons[3] = findViewById(R.id.opt4);

        loadQuestion();
    }

    void loadQuestion() {

        int wordIndex = random.nextInt(words.length);
        quizWord.setText(words[wordIndex][0]);

        int correct = random.nextInt(4);

        for (int i = 0; i < 4; i++) {

            if (i == correct)
                buttons[i].setText(words[wordIndex][1]);
            else
                buttons[i].setText(words[random.nextInt(words.length)][1]);

            int finalI = i;

            buttons[i].setOnClickListener(v -> {

                if (finalI == correct)
                    Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show();

                loadQuestion();
            });
        }
    }
}