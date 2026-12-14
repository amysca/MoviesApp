package com.example.livrable2.Vue;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.livrable2.Modele.Question;
import com.example.livrable2.R;

public class QuizActivity extends AppCompatActivity {
    private TextView tvQuestion;
    private ProgressBar progressBar;
    private Button button1;
    private Button button2;
    private Button button3;
    private Button button4;
    private ImageButton btnPreviousS;
    private ImageButton btnNextS;
    private int currentIndex = 0;
    private int score = 0;
    private int[] reponsesSelectionnees = {-1, -1, -1, -1, -1};
    private int violet = Color.parseColor("#4F3D7B");
    private int rose = Color.parseColor("#E93CAC");

    private  Question[] quiz = new Question[]{
            new Question(R.string.question1,R.string.Q1R1,R.string.Q1R2,R.string.Q1R3,R.string.Q1R4,1),
            new Question(R.string.question2,R.string.Q2R1,R.string.Q2R2,R.string.Q2R3,R.string.Q2R4,2),
            new Question(R.string.question3,R.string.Q3R1,R.string.Q3R2,R.string.Q3R3,R.string.Q3R4,3),
            new Question(R.string.question4,R.string.Q4R1,R.string.Q4R2,R.string.Q4R3,R.string.Q4R4,2),
            new Question(R.string.question5,R.string.Q5R1,R.string.Q5R2,R.string.Q5R3,R.string.Q5R4,3),

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);
        tvQuestion =findViewById(R.id.tvQuestion);
        progressBar = findViewById(R.id.progressBar);
        button1 =  findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        btnPreviousS = findViewById(R.id.btnPreviousS);
        btnNextS = findViewById(R.id.btnNextS);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reponsesSelectionnees[currentIndex] = 1;
                miseColor();
                button1.setBackgroundColor(rose);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reponsesSelectionnees[currentIndex] = 2;
                miseColor();
                button2.setBackgroundColor(rose);
            }
        });

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reponsesSelectionnees[currentIndex] = 3;
                miseColor();
                button3.setBackgroundColor(rose);
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reponsesSelectionnees[currentIndex] = 4;
                miseColor();
                button4.setBackgroundColor(rose);
            }
        });
        btnNextS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (reponsesSelectionnees[currentIndex] == -1) {
                    Toast.makeText(QuizActivity.this,
                            "Veuillez choisir une réponse",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (currentIndex < quiz.length - 1) {
                    currentIndex++;
                    updateQuestion();
                } else {
                    calculerScore();

                    button1.setVisibility(View.INVISIBLE);
                    button2.setVisibility(View.INVISIBLE);
                    button3.setVisibility(View.INVISIBLE);
                    button4.setVisibility(View.INVISIBLE);

                    btnPreviousS.setVisibility(View.INVISIBLE);
                    btnNextS.setVisibility(View.INVISIBLE);
                    progressBar.setVisibility(View.INVISIBLE);

                    tvQuestion.setText("QUIZ TERMINÉ !\nVotre score : "
                            + score + " / 5");
                }
            }
        });
        btnPreviousS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(currentIndex == 0){
                    Toast.makeText(QuizActivity.this  ,"No previous  question" , Toast.LENGTH_SHORT).show();
                }else{
                    currentIndex--;
                    updateQuestion();

                }
            }
        });

        updateQuestion();
    }
    private void updateQuestion() {

        tvQuestion.setText(quiz[currentIndex].getQuestion());

        button1.setText(quiz[currentIndex].getReponse1());
        button2.setText(quiz[currentIndex].getReponse2());
        button3.setText(quiz[currentIndex].getReponse3());
        button4.setText(quiz[currentIndex].getReponse4());

        progressBar.setProgress(currentIndex + 1);

        miseColor();

        if (reponsesSelectionnees[currentIndex] == 1) {
            button1.setBackgroundColor(rose);
        } else if (reponsesSelectionnees[currentIndex] == 2) {
            button2.setBackgroundColor(rose);
        } else if (reponsesSelectionnees[currentIndex] == 3) {
            button3.setBackgroundColor(rose);
        } else if (reponsesSelectionnees[currentIndex] == 4) {
            button4.setBackgroundColor(rose);
        }
    }
    private void miseColor(){
        button1.setBackgroundColor(violet);
        button2.setBackgroundColor(violet);
        button3.setBackgroundColor(violet);
        button4.setBackgroundColor(violet);

    }
    private void calculerScore() {

        score = 0;

        for (int i = 0; i < quiz.length; i++) {

            if (reponsesSelectionnees[i] == quiz[i].getBonneReponse()) {
                score++;
            }
        }
    }

}
