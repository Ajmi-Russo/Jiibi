package com.studentbudget.models;

import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Utilisateur {
    private double budget;
    private List<Depense> Depenses;
    private List<Emprunt> Emprunts;
    private List<Transaction> transactions;

    public Etudiant() {
        Depenses = new ArrayList<>();
        Emprunts = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public Etudiant(int id, String nom, String email, double budget) {
        super(id, nom, email);
        this.budget = budget;
        Depenses = new ArrayList<>();
        Emprunts = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public void ajouterDepense(Depense d) {
        Depenses.add(d);
        budget -= d.getMontant();
    }

    public void ajouterEmprunt(Emprunt e) {
        Emprunts.add(e);
    }

    public void recevoirTransaction(Transaction t) {
        transactions.add(t);
        budget += t.getMontant();
    }

    public void afficherBudget() {
        System.out.println("Budget actuel: " + budget + " DT");
    }
}

