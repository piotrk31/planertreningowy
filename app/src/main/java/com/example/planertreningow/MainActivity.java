package com.example.planertreningow;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int EXERCISE_COUNT = 6;
    private static final String INITIAL_EXERCISE_LABEL = "Losuj ćwiczenie";

    private final int[] exerciseDrawables = {
            R.drawable.cwiczenie1,
            R.drawable.cwiczenie2,
            R.drawable.cwiczenie3,
            R.drawable.cwiczenie4,
            R.drawable.cwiczenie5,
            R.drawable.cwiczenie6
    };

    private final String[] exerciseNames = {
            "Przysiad",
            "Pompki",
            "Plank",
            "Wykroki",
            "Burpees",
            "Podciąganie"
    };

    private final Random random = new Random();

    private ImageView ivExercise;
    private TextView tvExerciseName;
    private TextView tvCurrentSets;
    private TextView tvTotalSets;

    private int currentSets = 0;
    private int totalSets = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivExercise = findViewById(R.id.ivExercise);
        tvExerciseName = findViewById(R.id.tvExerciseName);
        tvCurrentSets = findViewById(R.id.tvCurrentSets);
        tvTotalSets = findViewById(R.id.tvTotalSets);

        Button btnRandomExercise = findViewById(R.id.btnRandomExercise);
        Button btnDecrement = findViewById(R.id.btnDecrement);
        Button btnIncrement = findViewById(R.id.btnIncrement);
        Button btnNextExercise = findViewById(R.id.btnNextExercise);
        Button btnReset = findViewById(R.id.btnReset);

        resetWorkout();

        btnRandomExercise.setOnClickListener(v -> drawRandomExercise());
        btnIncrement.setOnClickListener(v -> incrementCurrentSets());
        btnDecrement.setOnClickListener(v -> decrementCurrentSets());
        btnNextExercise.setOnClickListener(v -> moveToNextExercise());
        btnReset.setOnClickListener(v -> resetWorkout());
    }

    private void drawRandomExercise() {
        int drawnNumber = random.nextInt(EXERCISE_COUNT) + 1; // 1..6
        int index = drawnNumber - 1;

        ivExercise.setImageResource(exerciseDrawables[index]);
        tvExerciseName.setText(exerciseNames[index]);

        currentSets = 0;
        updateUi();
    }

    private void incrementCurrentSets() {
        currentSets++;
        updateUi();
    }

    private void decrementCurrentSets() {
        if (currentSets > 0) {
            currentSets--;
            updateUi();
        }
    }

    private void moveToNextExercise() {
        totalSets += currentSets;
        drawRandomExercise();
    }

    private void resetWorkout() {
        currentSets = 0;
        totalSets = 0;
        ivExercise.setImageResource(R.drawable.cwiczenie0);
        tvExerciseName.setText(INITIAL_EXERCISE_LABEL);
        updateUi();
    }

    private void updateUi() {
        tvCurrentSets.setText(String.valueOf(currentSets));
        tvTotalSets.setText("Łączna liczba serii: " + totalSets);
    }
}