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
import com.example.livrable2.R;
import com.google.android.material.snackbar.Snackbar;

public class LoginActivity extends AppCompatActivity {
    private EditText edUsernameLogin;
    private EditText edPassword;
    private Button btnLogin;
    private Button btnRegister;
    private View linearLayout;
    private Controle controle;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edUsernameLogin = findViewById(R.id.edUsernameLogin);
        edPassword = findViewById(R.id.edPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        linearLayout=findViewById(R.id.linearLayout);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                controle = new Controle(LoginActivity.this, edUsernameLogin.getText().toString());
                String message = controle.recupUser(edUsernameLogin.getText().toString(), edPassword.getText().toString());

                String username = edUsernameLogin.getText().toString();
                String password = edPassword.getText().toString();


                if(username.length() == 0){
                    edUsernameLogin.requestFocus();
                    edUsernameLogin.setError("vous devez renseigner le Nom d'utilisateur");
                 } else if (!ValidationUsername.checkUsername(username)) {
                    edUsernameLogin.requestFocus();
                    edUsernameLogin.setError("Le format du nom d'utilisateur est incorrect");
                }else if(password.length() == 0){
                    edPassword.requestFocus();
                    edPassword.setError("vous devez renseigner le mot de passe");
                } else if(!(password.matches("[a-zA-Z0-9.@$ -]{8,14}"))){
                    edPassword.requestFocus();
                    edPassword.setError("Le format du mot passe est incorrect");
                }else { switch (message) {
                    case "User introuvable,veuillez créer un compte":
                        Snackbar snackbar = Snackbar.make(linearLayout,"Non enregistrer",Snackbar.LENGTH_LONG)
                                .setAction("S'enregistrer?", new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        Intent i = new Intent(LoginActivity.this, RegisterActivity.class);
                                        startActivity(i);
                                    }
                                });
                        snackbar.setActionTextColor(Color.parseColor("#E93CAC"));
                        snackbar.getView().setBackgroundTintList(ColorStateList.valueOf(Color.WHITE));
                        View v = snackbar.getView();
                        TextView tvGauche = v.findViewById(com.google.android.material.R.id.snackbar_text);
                        tvGauche.setTextColor(Color.parseColor("#2D2058"));
                        snackbar.show();

                        break;
                    case "Password erroné":
                        Snackbar snackbar1 = Snackbar.make(linearLayout,"Password erroné",Snackbar.LENGTH_LONG);
                        snackbar1.getView().setBackgroundTintList(ColorStateList.valueOf(Color.WHITE));
                        View r = snackbar1.getView();
                        TextView tvGauche1 = r.findViewById(com.google.android.material.R.id.snackbar_text);
                        tvGauche1.setTextColor(Color.parseColor("#2D2058"));
                        snackbar1.show();

                        break;
                    case "Ok":
                        Intent i = new Intent(LoginActivity.this, PubliciteActivity.class);
                        startActivity(i);
                        finish();
                        break;
                }
                }


            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(i);
            }
        });
    } }
