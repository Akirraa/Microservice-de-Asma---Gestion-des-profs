# GestionProf - Microservice de Gestion des Professeurs

Ce microservice fait partie d'une architecture orientée services permettant de gérer les données relatives aux professeurs.

## 🚀 Fonctionnalités
- **Gestion CRUD** : Création, lecture, mise à jour et suppression des professeurs.
- **API REST Automatique** : Grâce à Spring Data REST, tous les endpoints sont exposés immédiatement.
- **Population au démarrage** : Des données de test sont injectées automatiquement lors du lancement (e.g., Professeur Kahlaoui, Belhiba, Manai).
- **H2 Console** : Accès direct à la base de données en mémoire pour le débogage.

## 🛠️ Stack Technique
- **Framework** : Spring Boot 2.7.18
- **Langage** : Java 11 (JDK 11)
- **Base de données** : H2 (Base de données en mémoire)
- **Outils** : JPA, Lombok, Spring Data REST
- **Conteneurisation** : Docker

## 📥 Prérequis
- Java 11
- Maven (optionnel, `mvnw` inclus)

## 🏃 Lancement Local
Pour démarrer le microservice, exécutez la commande suivante :
```bash
./mvnw clean spring-boot:run
```
L'application sera accessible sur le port **8082**.

## 📊 Endpoints Clés

| Endpoint | Description |
| :--- | :--- |
| `GET /professeurs` | Liste de tous les professeurs |
| `POST /professeurs` | Ajouter un nouveau professeur |
| `GET /professeurs/{id}` | Détails d'un professeur spécifique |
| `GET /h2` | Console H2 (JDBC URL: `jdbc:h2:mem:testdb`, User: `sa`) |
| `GET /actuator/health` | État de santé du service |

## 🐳 Dockerisation

1. **Générer le JAR** :
   ```bash
   ./mvnw clean package -DskipTests
   ```
2. **Construire l'image** :
   ```bash
   docker build -t gestion-prof .
   ```
3. **Lancer le conteneur** :
   ```bash
   docker run -p 8082:8082 gestion-prof
   ```

## 📬 Contact
**Auteur** : [Asma Belhiba](https://github.com/AsmaBelhiba)