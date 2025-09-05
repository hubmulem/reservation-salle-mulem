# Système de Réservation de Salles de Classe

## 1. Description du projet

Ce projet est une application de réservation de salles de classe pour une université.  
Il permet aux utilisateurs de :

- Consulter la liste des salles disponibles.
- Réserver une salle pour un créneau horaire donné.
- Gérer les utilisateurs et les salles (CRUD).
---

## 2. Architecture

L’application suit une architecture en **couches** :

- **Présentation (Controller)**
- **Service Métier (Service)**
- **DAO / Repository**
- **Entités (Entity)**

### Diagramme en couches

```plantuml
@startuml
skinparam rectangle {
  BackgroundColor<<Controller>> LightBlue
  BackgroundColor<<Service>> LightGreen
  BackgroundColor<<Repository>> LightYellow
  BackgroundColor<<Entity>> LightGray
}

rectangle "Présentation (Controllers)" <<Controller>> {
  rectangle "ReservationController" 
  rectangle "SalleController" 
  rectangle "UtilisateurController"
}

rectangle "Service Métier" <<Service>> {
  rectangle "ReservationService" 
  rectangle "SalleService" 
  rectangle "UtilisateurService"
}

rectangle "DAO (Repositories)" <<Repository>> {
  rectangle "ReservationRepository" 
  rectangle "SalleRepository" 
  rectangle "UtilisateurRepository"
}

rectangle "Entités (JPA)" <<Entity>> {
  rectangle "Reservation" 
  rectangle "Salle" 
  rectangle "Utilisateur"
}

' Relations
ReservationController --> ReservationService
SalleController --> SalleService
UtilisateurController --> UtilisateurService

ReservationService --> ReservationRepository
SalleService --> SalleRepository
UtilisateurService --> UtilisateurRepository

ReservationRepository --> Reservation
SalleRepository --> Salle
UtilisateurRepository --> Utilisateur
@enduml

---

### Diagramme de classes
@startuml
class Utilisateur {
    - id : Long
    - nom : String
    - role : String
}

class Salle {
    - id : Long
    - nom : String
    - capacite : int
}

class Reservation {
    - id : Long
    - date : LocalDate
    - heureDebut : LocalTime
    - heureFin : LocalTime
    - valide : boolean
    + getDuree() : int
}

' Associations
Reservation --> "1" Salle
Reservation --> "1" Utilisateur
@enduml


---

## 3. Fonctionnalités principales

- Réservation de salle avec vérification des conflits.
- Gestion des utilisateurs (CRUD).
- Gestion des salles (CRUD).
- Tests automatisés : **unitaires** et **slice tests** (Web/DAO).

---

## 4. Technologies utilisées

- Java 17 / 24
- Spring Boot 3.5.5
- Spring Data JPA
- H2 Database (test) 
- JUnit 5, Mockito
- PlantUML pour la documentation graphique

---

## 5. Instructions pour lancer le projet

1. Cloner le dépôt :
```bash
git clone <URL_DU_DEPOT>
