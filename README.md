<<<<<<< HEAD
# JIIBI
By Ajmi Med Aziz, Lina Taboubi, Yassine Cherif, Motaz Dellai &amp; Wissal Boularess
=======
# 🎓 Student Budget Management App

## 📌 Project Pitch

A simple application that helps students manage their budget, track expenses, handle loans (emprunts), and receive money from parents.

---

## 🎯 Problem & Solution

Many students struggle to manage their daily expenses and track their financial activities.

Our solution provides:

* Expense tracking 💸
* Loan management 💳
* Money transfer from parents 🔁
* Points/reward system ⭐

---

## 👥 Team Members & Roles

| Name              | Role                | Feature                         |
| --------          | ------------------- | ---------------------           |
| Ajmi Med Aziz     | Git Organizer + Dev | Utilisateur & parent & admin    |
| lina taboubi 2    | Scrum Master + Dev  | Étudiant                        |
| wissal boulares 3 | Dev                 | Dépenses                        |
| yassine cherif 4  | Dev                 | Emprunts                        |
| motaz dellai      | Dev                 | Transactions & Points           |

---

## ⚙️ Features

* 👤 User management (Utilisateur, Admin, Parent)
* 🎓 Student budget tracking
* 💸 Expense management (Depense)
* 💳 Loan system (Emprunt)
* 🔁 Transactions (Parent → Étudiant)
* ⭐ Points system

---

## 🧱 Project Structure

```
src/
 └── com/studentbudget/models/
     ├── Main.java
     ├── Utilisateur.java
     ├── Etudiant.java
     ├── Parent.java
     ├── Admin.java
     ├── Depense.java
     ├── Emprunt.java
     ├── Transaction.java
     └── Points.java
```

---

## ▶️ How to Run

Compile:

```
javac -d out src/com/studentbudget/models/*.java
```

Run:

```
java -cp out com.studentbudget.models.Main
```

---

## 🖥 Example Output

```
=== Student Budget App — Sprint 1 ===
Depense: Food - 20 DT
Transaction: 30 DT le today
Budget actuel: 110 DT
Points gagnés: 10
Admin: statistiques système...
```

---

## 🎨 Figma Prototype

👉 (Put your Figma link here)

---

## 📊 Git Workflow

* Each member works on a separate branch:

  * feature/utilisateur
  * feature/etudiant
  * feature/depense
  * feature/emprunt
  * feature/transaction-points
* Pull Requests are used before merging into `main`
* Code review is required

---

## 🚀 Sprint 1 Status

* ✅ UML diagrams created
* ✅ Java skeleton implemented
* ✅ Main.java working
* ⏳ UI (Figma) in progress

---
..
>>>>>>> b06a37f (repo set by ajmi)
