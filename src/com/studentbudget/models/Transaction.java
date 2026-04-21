package com.studentbudget.models;

public class Transaction {
   private int id;
   private double montant;
   private String date;

   public Transaction() {
   }

   public Transaction(int var1, double var2, String var4) {
      this.id = var1;
      this.montant = var2;
      this.date = var4;
   }

   public double getMontant() {
      return this.montant;
   }

   public void afficher() {
      System.out.println("Transaction: " + this.montant + " DT le " + this.date);
   }
}
