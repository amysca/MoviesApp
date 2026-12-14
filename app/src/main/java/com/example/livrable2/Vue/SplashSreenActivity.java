package com.example.livrable2.Vue;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.livrable2.R;

public class SplashSreenActivity extends AppCompatActivity {
    private ImageView logo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_sreen);

        logo=findViewById(R.id.logo);
        logo.startAnimation(AnimationUtils.loadAnimation(this,R.anim.slide));
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i =new Intent(SplashSreenActivity.this, LoginActivity.class);
                startActivity(i);
                finish();

            }
        },5000);
    }
}