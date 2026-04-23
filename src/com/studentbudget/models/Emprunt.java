package com.studentbudget.models;

public class Emprunt {
    private double montant;
    private String statut;

    public Emprunt() {}

    public Emprunt(double montant, String statut) {
        this.montant = montant;
        this.statut = statut;
    }

    public void afficher() {
        System.out.println("Emprunt: " + montant + " DT - " + statut);
    }
}