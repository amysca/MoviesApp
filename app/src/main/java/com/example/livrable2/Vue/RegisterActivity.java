package com.example.livrable2.Vue;
import com.example.livrable2.Utils.ValidationUsername;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.livrable2.Controleur.Controle;
import com.example.livrable2.Modele.User;
import com.example.livrable2.R;
import com.google.android.material.snackbar.Snackbar;

public class RegisterActivity extends AppCompatActivity {


    private EditText edUsernameRegister;
    private EditText edEmail;
    private EditText edPasswordRegister;
    private Button btnRegister;
    private View linearLayout;
    private Controle controle;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);


        edUsernameRegister = findViewById(R.id.edUsernameRegister);
        edEmail = findViewById(R.id.edMail);
        edPasswordRegister = findViewById(R.id.edPasswordRegister);
        btnRegister = findViewById(R.id.btnRegister);
        linearLayout=findViewById(R.id.linearLayout);

        this.controle = new Controle(this, "");

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = edUsernameRegister.getText().toString();
                String email = edEmail.getText().toString();
                String password = edPasswordRegister.getText().toString();


                if(username.length() == 0){
                    edUsernameRegister.requestFocus();
                    edUsernameRegister.setError("vous devez renseigner le Nom d'utilisateur");
                } else if (!ValidationUsername.checkUsername(username)) {
                    edUsernameRegister.requestFocus();
                    edUsernameRegister.setError("Le format du nom d'utilisateur est incorrect");
                }else if(email.length() == 0){
                    edEmail.requestFocus();
                    edEmail.setError("vous devez renseigner l'adresse courriel");
                } else if(!(email.matches("[a-zA-Z0-9. -]{2,}[@][a-zA-Z0-1-]{2,}[.][a-z]{2,4}"))){
                    edEmail.requestFocus();
                    edEmail.setError("Le format de l'adresse courriel est incorrect");
                }else if(password.length() == 0){
                    edPasswordRegister.requestFocus();
                    edPasswordRegister.setError("vous devez renseigner le mot de passe");
                } else if(!(password.matches("[a-zA-Z0-9.@$ -]{8,14}"))){
                    edPasswordRegister.requestFocus();
                    edPasswordRegister.setError("Le format du mot de passe est incorrect");
                }else {
                    User user = new User(username,password,email);
                    controle.ajout(user);
                    Snackbar snackbar = Snackbar.make(linearLayout,"Compte créée avec succes",Snackbar.LENGTH_LONG)
                            .setAction("Se connecter ?", new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    Intent i = new Intent(RegisterActivity.this, LoginActivity.class);
                                    startActivity(i);
                                }
                            });
                    snackbar.setActionTextColor(Color.parseColor("#E93CAC"));
                    snackbar.getView().setBackgroundTintList(ColorStateList.valueOf(Color.WHITE));
                    View v = snackbar.getView();
                    TextView tvGauche = v.findViewById(com.google.android.material.R.id.snackbar_text);
                    tvGauche.setTextColor(Color.parseColor("#2D2058"));
                    snackbar.show();
                }
            }
        });
    }
}