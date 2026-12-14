package com.example.livrable2.Vue;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.livrable2.R;

public class PubliciteActivity extends AppCompatActivity {

    private VideoView videoPublicite;
    private Button btnPasser;
    private CountDownTimer timer;
    private boolean menuOuvert = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_publicite);

        videoPublicite = findViewById(R.id.videoPublicite);
        btnPasser = findViewById(R.id.btnPasser);

        // Desactiver le bouton au debut
        btnPasser.setEnabled(false);
        btnPasser.setText("Passer (5 s)");

        // Recuperer la video dans le dossier raw
        Uri uri = Uri.parse("android.resource://"
                + getPackageName() + "/"
                + R.raw.publicite_coiffure);

        // Demarrer la video et le compte a rebours
        videoPublicite.setOnPreparedListener(mp -> {

            videoPublicite.start();

            timer = new CountDownTimer(5000, 1000) {

                @Override
                public void onTick(long millisUntilFinished) {
                    btnPasser.setText("Passer ("
                            + ((millisUntilFinished + 999) / 1000)
                            + " s)");
                }

                @Override
                public void onFinish() {
                    btnPasser.setEnabled(true);
                    btnPasser.setText("Passer");
                }

            }.start();
        });

        // Lorsque la video se termine
        videoPublicite.setOnCompletionListener(mp -> {
            ouvrirMenu();
        });

        // Passer la publicite
        btnPasser.setOnClickListener(v -> {
            ouvrirMenu();
        });

        // Si la video ne fonctionne pas
        videoPublicite.setOnErrorListener((mp, what, extra) -> {
            ouvrirMenu();
            return true;
        });

        videoPublicite.setVideoURI(uri);
    }

    private void ouvrirMenu() {

        if (menuOuvert) {
            return;
        }

        menuOuvert = true;

        if (timer != null) {
            timer.cancel();
        }

        videoPublicite.stopPlayback();

        Intent i = new Intent(PubliciteActivity.this,
                MenuActivity.class);

        startActivity(i);
        finish();
    }

    @Override
    protected void onDestroy() {
        if (timer != null) {
            timer.cancel();
        }

        super.onDestroy();
    }
}