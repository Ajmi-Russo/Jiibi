package com.studentbudget.models;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Student Budget App — Sprint 1 ===");

        // Création utilisateur
        Etudiant e = new Etudiant(1, "Ali", "ali@mail.com", 100);

        // Dépense
        Depense d = new Depense("Food", 20);
        e.ajouterDepense(d);
        d.afficher();

        // Emprunt
        Emprunt emp = new Emprunt(50, "en cours");
        e.ajouterEmprunt(emp);
        emp.afficher();

        // Transaction (Parent → Étudiant)
        Parent p = new Parent(2, "Father", "father@mail.com");
        Transaction t = p.envoyerArgent(30);
        e.recevoirTransaction(t);
        t.afficher();

        // Budget final
        e.afficherBudget();

        // Points
        Points pts = new Points(10);
        pts.afficher();

        // Admin
        Admin admin = new Admin(3, "Admin", "admin@mail.com");
        admin.afficherStats();
    }
}