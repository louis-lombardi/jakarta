package io.github.louis.lavalle.models;

public class Tomato {
    private String email;
    private String password;


    public Tomato(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
}