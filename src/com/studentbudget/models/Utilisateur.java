package com.studentbudget.models;

public class Utilisateur {
    private int id;
    private String nom;
    private String email;

    public Utilisateur() {}

    public Utilisateur(int id, String nom, String email) {
        this.id = id;
        this.nom = nom;
        this.email = email;
    }

    public void afficherDetails() {
        System.out.println("Utilisateur: " + nom + " (" + email + ")");
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}