<<<<<<< HEAD
# JIIBI
By Ajmi Med Aziz, Lina Taboubi, Yassine Cherif, Motaz Dellai &amp; Wissal Boularess
=======
# 🎓 Student Budget Management App

## 📌 Project Pitch

A simple application that helps manage their budget, track expenses, handle loans ( emprunts ), and receive money from parents.

---

## 🎯 Problem & Solution

Many students struggle to manage their daily expenses and track their financial activities.

Our solution provides:

* Expense tracking 💸
* Loan management 💳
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
Transaction: 30 DT today
Budget actuel: 110 DT
Points gagnés: 10p
Admin: statistiques système...
```

---

## 🎨 Figma Prototype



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

## Commands For Teammates to Commit their work (follow steps)


1. First time setup
```
git clone https://github.com/Ajmi-Russo/Jiibi.git
cd Jiibi
```

2. Check current status
```
git status
```

3. Add your Java specific file (ONLY models folder)
```
ex: git add src/com/studentbudget/models/Admin.java
```

4. Commit your changes
```
git commit -m "your message here" (ex: git commit -m "updated Admin and Etudiant models")
```

5. Pull latest changes (IMPORTANT before push)
```
git pull origin main
```

6. Push your work
```
git push origin main
```



# ⚠️ IMPORTANT RULES

* ❌ Never skip git pull
* ❌ Don’t push without commit
* ❌ Don’t edit outside: src/com/studentbudget/models

* ✅ Always pull before push
* ✅ Commit small changes
..
>>>>>>> b06a37f (repo set by ajmi)
