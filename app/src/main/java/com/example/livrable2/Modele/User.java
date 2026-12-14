package com.example.livrable2.Modele;

public class User {
    public String UserName;
    public String Password;
    public String Email;

    public User(){}

    public User(String userName, String password, String email) {
        UserName = userName;
        Password = password;
        Email = email;
    }

    public String getUserName() {
        return UserName;
    }

    public String getPassword() {
        return Password;
    }

    public String getEmail() {
        return Email;
    }
}
