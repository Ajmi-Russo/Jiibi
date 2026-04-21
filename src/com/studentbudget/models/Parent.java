package com.studentbudget.models;

public class Parent extends Utilisateur {

    public Parent() {}

    public Parent(int id, String nom, String email) {
        super(id, nom, email);
    }

    public Transaction envoyerArgent(double montant) {
        return new Transaction(0, montant, "today");
    }
}