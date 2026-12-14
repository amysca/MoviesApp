package com.example.livrable2.Vue;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.livrable2.R;

public class MenuActivity extends AppCompatActivity {

    private Button btnFilm;
    private Button btnQuiz;
    private Button btnContact;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnFilm = findViewById(R.id.btnFilm);
        btnQuiz = findViewById(R.id.btnQuiz);
        btnContact = findViewById(R.id.btnContact);

        btnFilm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MenuActivity.this,FilmActivity.class);
                startActivity(i);
            }
        });
        btnQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MenuActivity.this,QuizActivity.class);
                startActivity(i);
            }
        });
        btnContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MenuActivity.this, ContactActivity.class);
                startActivity(i);
            }
        });

    }
}