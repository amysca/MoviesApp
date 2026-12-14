package com.example.livrable2.Modele;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.livrable2.Utils.MySQLiteOpenHelper;

public class AccesLocal {
    private String dbName = "users.db";
    private Integer dbversion = 1;
    private MySQLiteOpenHelper bdAccess;
    private SQLiteDatabase bd;

    public AccesLocal(Context contexte)
    {
        this.bdAccess = new MySQLiteOpenHelper(contexte, dbName, null, dbversion);
    }

    public void ajout(User user)
    {
        bd = bdAccess.getWritableDatabase();
        String req = "insert into User (UserName, Password, Email) values";
        req += "(\""+user.getUserName()+"\",\""+user.getPassword()+"\",\""+user.getEmail()+"\");";
        bd.execSQL(req);
    }

    public User recupUser(String nom_utilisateur) {
        bd = bdAccess.getReadableDatabase();
        User user = null;
        String req = "select * from User where UserName = '" + nom_utilisateur + "'";
        Cursor curseur = bd.rawQuery(req, null);
        curseur.moveToLast();
        if(!curseur.isAfterLast()){
            String username = curseur.getString(0);
            String password = curseur.getString(1);
            String email = curseur.getString(2);

            user = new User(username, password, email);
        }
        curseur.close();
        return user;
    }
}






