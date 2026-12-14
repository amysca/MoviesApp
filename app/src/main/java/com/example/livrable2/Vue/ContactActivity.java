package com.example.livrable2.Vue;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import com.example.livrable2.R;

public class ContactActivity extends AppCompatActivity {

    private MapActivity mapActivity;
    private Button btnPhone;
    private Button btnSms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        FragmentManager fragmentManager = this.getSupportFragmentManager();
        this.mapActivity = (MapActivity) fragmentManager.findFragmentById(R.id.fragment_map);


        btnPhone = findViewById(R.id.btnPhone);

        btnSms = findViewById(R.id.btnSms);
        //Programmer le bouton Appel
        btnPhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Uri number = Uri.parse("tel:5555215554" );
                Intent callIntent = new Intent(Intent.ACTION_DIAL, number);
                startActivity(callIntent);
            }

        });
        btnSms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Formatter le numéro de téléphone de l'émulateur
                String smsNumber = String.format("smsto:%s", "5555215554");
                //Ouvrir l'intent de SMS
                Intent smsIntent = new Intent(Intent.ACTION_SENDTO);
                //Passer le numéro de téléphone vers cet intent
                smsIntent.setData(Uri.parse(smsNumber));
                //Démarrer l'intent
                startActivity(smsIntent);
            }
        });


    }
}
