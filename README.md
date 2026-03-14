# 📝 TodoList - Application de Gestion de Tâches (Spring Boot)

## 🧠 Introduction

Le projet **TodoList** est une application web développée avec **Spring Boot** permettant de gérer une liste de tâches.

L'utilisateur peut :

* Ajouter des tâches
* Modifier des tâches
* Supprimer des tâches
* Marquer une tâche comme terminée
* Rechercher et filtrer les tâches

L’application utilise **Spring Boot + Thymeleaf + JPA** et respecte une architecture **MVC avec séparation des responsabilités**.

---

# 🎯 Objectifs du projet

L’objectif de ce projet est de :

* Mettre en pratique **Spring Boot**
* Implémenter un **CRUD complet**
* Respecter les principes **SOLID**
* Appliquer une architecture **Controller / Service / Repository**
* Créer une interface web dynamique avec **Thymeleaf**

---

# 🧩 Technologies utilisées

| Côté            | Technologie            | Description                |
| --------------- | ---------------------- | -------------------------- |
| Backend         | **Spring Boot 4**      | Framework principal        |
| Langage         | **Java 17**            | Langage principal          |
| Template        | **Thymeleaf**          | Génération dynamique HTML  |
| ORM             | **Spring Data JPA**    | Accès à la base de données |
| Base de données | **MySQL / SQL Server** | Stockage des tâches        |
| Build Tool      | **Maven**              | Gestion des dépendances    |
| Frontend        | **HTML + CSS**         | Interface utilisateur      |

---

# 🏗️ Architecture du projet

```
src/
├── main/
│   ├── java/com/todo/todolist/
│   │   ├── controller/
│   │   │   └── TaskController.java
│   │   ├── service/
│   │   │   └── TaskService.java
│   │   ├── repository/
│   │   │   └── TaskRepository.java
│   │   ├── model/
│   │   │   └── Task.java
│   │   └── TodolistApplication.java
│   │
│   └── resources/
│       ├── templates/
│       │   └── tasks.html
│       └── application.properties
```

Cette architecture respecte le principe de **séparation des responsabilités** :

* **Controller** → gère les requêtes HTTP
* **Service** → logique métier
* **Repository** → accès base de données
* **Model** → entité JPA

---

# 💻 Fonctionnalités principales

L'application permet de :

### 📌 Gestion des tâches

* Ajouter une tâche
* Modifier une tâche
* Supprimer une tâche
* Lister toutes les tâches
* Marquer une tâche comme **terminée**

### 🔎 Recherche et filtres

* Recherche par **titre**
* Filtre par **statut**

  * EN COURS
  * TERMINE

### 📊 Statistiques

L’interface affiche :

* Nombre total de tâches
* Nombre de tâches en cours
* Nombre de tâches terminées

---

# ⚙️ Installation et lancement du projet

## 1️⃣ Cloner le projet

```bash
git clone https://github.com/fatoumatabintouniang-collab/todoliste.git
cd todoliste
```

---

## 2️⃣ Configurer la base de données

Dans le fichier :

```
application.properties
```

Configurer :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todolist
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

---

## 3️⃣ Lancer l'application

Dans le terminal :

```bash
mvn spring-boot:run
```

ou lancer la classe :

```
TodolistApplication.java
```

---

## 🌐 Accéder à l'application

Une fois lancée :

```
http://localhost:8080/tasks
```

---

# 🔗 Routes principales

| Méthode | Route                      | Description         |
| ------- | -------------------------- | ------------------- |
| GET     | `/tasks`                   | Liste des tâches    |
| POST    | `/tasks/add`               | Ajouter une tâche   |
| POST    | `/tasks/update/{id}`       | Modifier une tâche  |
| GET     | `/tasks/delete/{id}`       | Supprimer une tâche |
| GET     | `/tasks/toggleStatus/{id}` | Changer le statut   |

---

# 👩‍💻 Auteur

Nom complet :
1.Fatoumata Bintou Niang (email:fatoumatabintou.niang@unchk.edu.sn & INE: N04005020202)




