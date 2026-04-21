package com.studentbudget.models;

public class Admin extends Utilisateur {

    public Admin() {}

    public Admin(int id, String nom, String email) {
        super(id, nom, email);
    }

    public void afficherStats() {
        System.out.println("Admin: statistiques système...");
    }
}