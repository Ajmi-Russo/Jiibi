package com.studentbudget.models;

public class Points {
   private int valeur;

   public Points() {
   }

   public Points(int var1) {
      this.valeur = var1;
   }

   public void afficher() {
      System.out.println("Points gagnés: " + this.valeur);
   }
}