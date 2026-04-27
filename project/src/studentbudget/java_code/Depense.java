package com.studentbudget.models;

public class Depense {
   private String categorie;
   private double montant;

   public Depense() {
   }

   public Depense(String var1, double var2) {
      this.categorie = var1;
      this.montant = var2;
   }

   public void afficher() {
      System.out.println("Depense: " + this.categorie + " - " + this.montant + " DT");
   }

   public double getMontant() {
      return this.montant;
   }
}
