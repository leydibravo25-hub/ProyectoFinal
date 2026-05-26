package com.leydisystems.proyectoarchivos.clases;

public class User {
    // Username
    private String username;

    // Password
    private String password;

    // Constructor
    public User(String username,
                String password) {

        this.username = username;
        this.password = password;
    }

    // Validate login
    public boolean validateLogin(String user,
                                 String pass) {

        return username.equals(user)
                && password.equals(pass);
    }
}
