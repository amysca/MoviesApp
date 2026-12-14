package com.example.livrable2.Controleur;

import android.content.Context;

import com.example.livrable2.Modele.AccesLocal;
import com.example.livrable2.Modele.User;

public class Controle {

    private User user;
    private AccesLocal accesLocal;

    public Controle(Context contexte, String username){
        accesLocal = new AccesLocal(contexte);
        user = accesLocal.recupUser(username);
    }

    public void ajout(User u){
        this.user = u;
        accesLocal.ajout(user);
    }

    public String recupUser(String username, String passsword) {
        user = accesLocal.recupUser(username);

        if(user ==  null) {
            return "User introuvable,veuillez créer un compte";
        } else if(user.getPassword().matches(passsword)) {
            return "Ok";
        } else {
            return "Password erroné";
        }
    }


}

