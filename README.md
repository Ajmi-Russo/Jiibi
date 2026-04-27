# Jiibi — Student Budget Management Platform

[![Jira](https://img.shields.io/badge/Jira-Project_Board-0052CC?style=flat&logo=jira)](https://linatabboubi.atlassian.net/jira/software/projects/JIBI/summary?fbclid=IwY2xjawRbOSVleHRuA2FlbQIxMABicmlkETFmajNvaGhXWjVOaUtDZDlVc3J0YwZhcHBfaWQQMjIyMDM5MTc4ODIwMDg5MgABHkuq2bvso53xrqSzvkpd2ueOqVivspkbwLG7FRejIZ_VvGvzSKtsWXJeFo8K_aem_qjICAYxwaOmXn2LTmFo20w) [![Figma](https://img.shields.io/badge/Figma-Design_File-F24E1E?style=flat&logo=figma)](https://www.figma.com/make/GhnpqEP6sQp020CxQW5QIP/Application-de-gestion-financi%C3%A8re?t=O8o3sChbW4hnFSDN-0) [![Rapport](https://img.shields.io/badge/Rapport-AGL_PDF-DC143C?style=flat&logo=adobeacrobatreader)](https://drive.google.com/file/d/1HS4_RZ5-2f2H4RDT0NXVQnE9tmiSvG1H/view?usp=sharing)

Jiibi is a mobile application designed to help students manage their finances autonomously. It provides tools for tracking expenses, borrowing money, receiving transfers from parents, and earning reward points — all within a secure, role-based platform.

---

## Table of Contents

- [Team](#team)
- [Overview](#overview)
- [Architecture](#architecture)
- [Actors & Roles](#actors--roles)
- [Features by Module](#features-by-module)
  - [1. User (Utilisateur)](#1-user-utilisateur)
  - [2. Student (Etudiant)](#2-student-etudiant)
  - [3. Expenses (Depenses)](#3-expenses-depenses)
  - [4. Loan (Emprunt)](#4-loan-emprunt)
  - [5. Transaction](#5-transaction)
  - [6. Points](#6-points)
  - [7. Admin](#7-admin)
- [Data Model](#data-model)
- [Sequence Diagrams Summary](#sequence-diagrams-summary)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)

---

## Team

| Name | Role | Worked On |
|------|------|-----------|
| Med Aziz Ajmi | Developer & Product Owner | Utilisateur, Parent & Admin |
| Lina Taboubi | Developer & Scrum Master | Etudiant |
| Motaz Dellai | Developer | Transaction & Points System |
| Med Yassine Cherif | Developer | Emprunt System |
| Wissal Boulares | Developer | Gestion des Dépenses |

---

## Overview

Jiibi bridges the gap between students and their parents by providing a structured financial environment. Students can consult their budget, add expenses, request loans, and earn reward points. Parents can send money and monitor transfers. Admins maintain platform integrity.

---

## Architecture

The system follows a three-tier architecture involving the user (actor), the application layer (System), domain entities (Depense, Emprunt, Points, Transaction), and a persistent database (DB).

All interactions are modeled with UML sequence diagrams and a unified class diagram, ensuring clear separation of concerns between layers.

---

## Actors & Roles

| Actor | Description |
|-------|-------------|
| Utilisateur | Base entity for all authenticated accounts (Student, Parent, Admin) |
| Etudiant | Primary user; manages their own budget, expenses, loans, and points |
| Parent | Sends money to a student and consults transfer history |
| Admin | Manages users and oversees all transactions on the platform |

---

## Features by Module

### 1. User (Utilisateur)

The `Utilisateur` class is the root entity for authentication and identity. Every account in the system inherits from it.

**Attributes:** `id: int`, `nom: String`, `email: String`

**Registration flow:**
1. The user submits their information to the system.
2. The system validates the input data.
3. If valid, the system calls `enregistrerUtilisateur()` to persist the record in the database.
4. The database confirms with `OK`, and the user receives a "compte créé" confirmation.

Subclasses `Etudiant`, `Parent`, and `Admin` all extend `Utilisateur` through inheritance.

---

### 2. Student (Etudiant)

The student is the central actor of the platform. Their account holds a `budget: double` field that evolves with every financial action they take.

**Available actions (Use Cases):**
- Consulter budget
- Gérer dépenses
- Rembourser emprunt
- Payer en ligne
- Emprunter argent (includes: Ajouter ami)
- Gagner points (extends from actions performed)

The student's budget is updated in real time as expenses are added, loans are processed, and transactions are received.

---

### 3. Expenses (Depenses)

The `Depense` entity tracks individual student spending.

**Attributes:** `categorie: String`, `montant: double`

**Expense creation flow:**
1. The student triggers "ajouter depense".
2. The system calls `create()` on a new `Depense` object.
3. `saveDepense()` persists the record to the database.
4. `updateBudget(-montant)` deducts the amount from the student's budget.
5. The database returns `OK`, and a confirmation is sent back to the student.

A student can have zero or more expenses (`0..*` relationship with `Etudiant`).

---

### 4. Loan (Emprunt)

The `Emprunt` entity handles peer-to-peer loan requests between a student and a parent.

**Attributes:** `montant: double`, `statut: String`

**Loan request flow:**
1. The student sends a loan request ("demander emprunt") to the parent.
2. The parent forwards it to the system ("envoyer demande").
3. The system evaluates the request with an `alt` block:
   - **[accepté]:** The parent accepts. The system calls `create()` and `saveEmprunt()`, then notifies the student with "accepté".
   - **[refusé]:** The parent refuses. The system returns "refusé" to the student.

The loan status (`statut`) is updated to reflect the outcome.

---

### 5. Transaction

The `Transaction` entity records all monetary transfers between parents and students.

**Attributes:** `id: int`, `montant: double`, `date: String`

**Money transfer flow:**
1. The parent triggers "envoyer argent" to the student.
2. The system calls `create()` on a new `Transaction`.
3. `saveTransaction()` persists the record.
4. `updateBudget(+montant)` adds the amount to the student's budget.
5. Both the student and the parent receive a "notification" confirming the transfer.

A parent can send multiple transactions (`0..*`) and a student can receive multiple transactions (`0..*`).

---

### 6. Points

The `Points` entity manages a gamification layer that rewards students for their activity on the platform.

**Attributes:** `valeur: int`

**Points calculation flow:**
1. The student performs an action ("effectuer action") — such as adding an expense or completing a payment.
2. The system calls `calculerPoints()` internally.
3. The computed `valeur` is returned.
4. `updatePoints()` persists the new points balance to the database.
5. The student sees their updated points ("afficher points").

Each student has exactly one `Points` record (`1` to `1` relationship).

---

### 7. Admin

The admin role is responsible for platform oversight and user management.

**Available actions (Use Cases):**
- Gérer transactions: view, filter, and manage all financial transactions on the platform
- Gérer utilisateurs: create, update, deactivate, or delete user accounts

**Statistics flow:**
1. The admin requests platform statistics ("demander statistiques").
2. The system calls `getStats()` on the database.
3. The database returns the relevant data ("données").
4. The admin interface renders the statistics ("afficher statistiques").

---

## Data Model

The class diagram below summarizes the relationships between all domain entities:

```
Utilisateur
├── Etudiant         (budget: double)
│   ├── possède →    Depense (0..*)   [categorie, montant]
│   ├── fait →       Emprunt (0..*)   [montant, statut]
│   └── gagne →      Points (1)       [valeur]
├── Parent
│   ├── envoie →     Transaction (0..*)
│   └── reçoit →     Transaction (0..*)
└── Admin
```

`Transaction` links `Parent` and `Etudiant` — a parent sends a transaction and the student receives it.

---

## Sequence Diagrams Summary

| Diagram | Actors Involved | Key Methods |
|---------|----------------|-------------|
| Inscription | Utilisateur, System, DB | `valider données`, `enregistrer utilisateur` |
| Consulter budget | Etudiant, System, DB | `getBudget()` |
| Ajouter dépense | Etudiant, System, Depense, DB | `create()`, `saveDepense()`, `updateBudget(-montant)` |
| Demander emprunt | Etudiant, Parent, System, Emprunt, DB | `create()`, `saveEmprunt()` |
| Envoyer argent | Parent, Etudiant, System, Transaction, DB | `create()`, `saveTransaction()`, `updateBudget(+montant)` |
| Gagner points | Etudiant, System, Points, DB | `calculerPoints()`, `updatePoints()` |
| Statistiques admin | Admin, System, DB | `getStats()` |

---

## Tech Stack

> Adapt this section to your actual implementation.

| Layer | Technology |
|-------|-----------|
| Mobile Frontend | Flutter / React Native |
| Backend API | Spring Boot / Node.js |
| Database | MySQL / PostgreSQL |
| Authentication | JWT |
| Architecture | MVC / REST API |

---

## Getting Started

```bash
# Clone the repository
git clone https://github.com/your-username/jiibi.git
cd jiibi

# check status
git status
```
---

## Contributing

1. Work the repository.
2. Create a feature branch: `git checkout -b feature/my-feature`
3. Commit your changes: `git commit -m "feat: add my feature"`
4. Push to the branch: `git push origin feature/my-feature`
5. Open a Pull Request.

---
## Folder Structure

```markdown
JIIBI/
├── FIGMA_maquettes-captures/
│   ├── JIIBI-FIGMA (1).jpg
│   ├── JIIBI-FIGMA (2).jpg
│   ├── JIIBI-FIGMA (3).jpg
│   ├── JIIBI-FIGMA (4).jpg
│   ├── JIIBI-FIGMA (5).jpg
│   ├── JIIBI-FIGMA (6).jpg
│   ├── JIIBI-FIGMA (7).jpg
│   ├── JIIBI-FIGMA (8).jpg
│   ├── JIIBI-FIGMA (9).jpg
│   └── JIIBI-FIGMA (10).jpg
├── PUML_generated/
│   ├── diagram_CasUt/
│   │   ├── diagram_cas_ut (1).jpg
│   │   └── diagram_cas_ut (2).jpg
│   ├── diagram_Cl/
│   │   ├── diagram_cl (1).png
│   │   ├── diagram_cl (2).png
│   │   ├── diagram_cl (3).png
│   │   ├── diagram_cl (4).png
│   │   ├── diagram_cl (5).png
│   │   ├── diagram_cl (6).png
│   │   ├── diagram_cl (7).png
│   │   └── diagram_cl (8).png
│   └── Jiibi_diagram/
│       └── Jiibi_diagram.svg
├── javaCompiler/
│   └── studentbudget/
│      ├── Admin.java
│      ├── Depense.java
│      ├── Emprunt.java
│      ├── Etudiant.java
│      ├── Main.java
│      ├── Parent.java
│      ├── Points.java
│      ├── Transaction.java
│      └── Utilisateur.java
├── src/
│   ├── studentbudget/java/
│   │   ├── Admin.java
│   │   ├── Depense.java
│   │   ├── Emprunt.java
│   │   ├── Etudiant.java
│   │   ├── Main.java
│   │   ├── Parent.java
│   │   ├── Points.java
│   │   ├── Transaction.java
│   │   └── Utilisateur.java
│   └── puml/
│       ├── admin.puml
│       ├── depenses.puml
│       ├── emprunt.puml
│       ├── etudiant.puml
│       ├── jiibi_diagram.puml
│       ├── points.puml
│       ├── transaction.puml
│       └── utilisateur.puml
└── README.md
```

---
## Java Compiler :

# 1. Compile

```
javac -d javaCompiler project/src/com/studentbudget/models/*.java
```
# 2. Execute

```
java -cp javaCompiler com.studentbudget.models.Main
```

---
