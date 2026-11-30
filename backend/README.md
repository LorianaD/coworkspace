# CoWork'Space — Backend

## Présentation

CoWork'Space est une application web de gestion et de réservation d'espaces de coworking.

Le backend fournit une API REST destinée à communiquer avec le frontend Angular. Il assure la gestion des données, l'application des règles métier, l'authentification et la sécurisation des fonctionnalités de l'application.

Le projet est actuellement en cours de développement.

## Stack technique

| Technologie | Version | Utilisation |
|---|---|---|
| Java | 25 | Langage de programmation |
| Spring Boot | 4.2.0 | Framework backend |
| Spring Web | — | Développement de l'API REST |
| Spring Data JPA | — | Accès aux données |
| Hibernate | — | ORM |
| Spring Security | — | Authentification et sécurité |
| Spring Validation | — | Validation des données |
| PostgreSQL | 18 | Base de données relationnelle |
| Flyway | — | Gestion des migrations SQL |
| Maven | Wrapper | Gestion des dépendances et du build |
| JUnit | — | Tests automatisés |
| Mockito | — | Simulation des dépendances lors des tests |
| Spring Boot DevTools | — | Outils de développement |

## Prérequis

Avant de démarrer le projet, installer :

- Java JDK 25
- PostgreSQL 18
- Git
- Un environnement de développement, comme Visual Studio Code ou IntelliJ IDEA
- pgAdmin 4 (facultatif)

Maven est disponible via le Maven Wrapper fourni dans le projet. Il n'est donc pas nécessaire de l'installer séparément.

Vérifier l'installation de Java :

```bash
java -version
```

## Installation

### 1. Cloner le dépôt

```bash
git clone https://github.com/LorianaD/coworkspace.git
```

### 2. Accéder au backend

```bash
cd coworkspace/backend
```

### 3. Configurer les variables d'environnement

Créer un fichier `.env` à partir du fichier `.env.example`.

**Windows (CMD / Cmder)**

```bash
copy .env.example .env
```

**macOS / Linux**

```bash
cp .env.example .env
```

Renseigner les variables d'environnement :

```env
# Application
SERVER_PORT=8080

# PostgreSQL
DB_HOST=localhost
DB_PORT=5432
DB_NAME=coworkspace
DB_USERNAME=postgres
DB_PASSWORD=
```

La variable `DB_PASSWORD` doit contenir le mot de passe de l'utilisateur PostgreSQL local.

Le fichier `.env` est ignoré par Git et ne doit jamais être publié sur le dépôt distant.

### 4. Créer la base de données

Depuis pgAdmin ou un client PostgreSQL, exécuter :

```sql
CREATE DATABASE coworkspace;
```

Vérifier que le serveur PostgreSQL est démarré avant de lancer le backend.

## Démarrage du projet

### Windows

```bash
mvnw.cmd spring-boot:run
```

### macOS / Linux

```bash
./mvnw spring-boot:run
```

Si nécessaire, ajouter les droits d'exécution au Maven Wrapper :

```bash
chmod +x mvnw
```

Le serveur backend est accessible à l'adresse suivante :

http://localhost:8080

À ce stade du développement, aucune page d'accueil n'est définie sur la route `/`.

## Base de données et migrations

Le projet utilise PostgreSQL comme système de gestion de base de données et Flyway pour versionner les modifications du schéma.

Les fichiers de migration sont situés dans :

```text
src/main/resources/db/migration/
```

Convention de nommage :

```text
V1__create_users_table.sql
V2__create_workspaces_table.sql
V3__create_reservations_table.sql
```

Ces noms sont donnés à titre d'exemple.

Les migrations sont exécutées automatiquement au démarrage de l'application.

Flyway utilise la table `flyway_schema_history` pour enregistrer l'historique des migrations exécutées.

Une migration déjà appliquée ne doit pas être modifiée. Toute évolution du schéma doit faire l'objet d'une nouvelle migration.

## Structure du projet

```text
backend/
├── .mvn/
│   └── wrapper/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── coworkspace/
│   │   │           └── backend/
│   │   │               └── BackendApplication.java
│   │   └── resources/
│   │       ├── db/
│   │       │   └── migration/
│   │       └── application.properties
│   └── test/
│       └── java/
├── .env
├── .env.example
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

L'architecture sera complétée progressivement au cours du développement.

## Commandes Maven

### Exécuter les tests

**Windows**

```bash
mvnw.cmd test
```

**macOS / Linux**

```bash
./mvnw test
```

### Nettoyer le projet

**Windows**

```bash
mvnw.cmd clean
```

**macOS / Linux**

```bash
./mvnw clean
```

### Compiler et générer le fichier JAR

**Windows**

```bash
mvnw.cmd clean package
```

**macOS / Linux**

```bash
./mvnw clean package
```

Le fichier JAR généré est disponible dans le dossier `target/`.

## Sécurité

Spring Security est intégré au projet.

En attendant l'implémentation du système d'authentification, Spring Boot génère automatiquement un utilisateur de développement :

- Identifiant : `user`
- Mot de passe : généré au démarrage et affiché dans le terminal

Ce système est temporaire et ne doit pas être utilisé en production.

Les identifiants de connexion à PostgreSQL sont indépendants des identifiants Spring Security.

## État du développement

- [x] Initialisation du projet Spring Boot
- [x] Configuration de Maven
- [x] Configuration de PostgreSQL
- [x] Configuration de Flyway
- [x] Configuration des variables d'environnement
- [x] Premier test de démarrage de l'application
- [ ] Mise en place de l'architecture backend
- [ ] Création des migrations métier
- [ ] Création des entités
- [ ] Développement des repositories
- [ ] Développement des services métier
- [ ] Développement des contrôleurs REST
- [ ] Authentification et autorisation
- [ ] Gestion des erreurs
- [ ] Tests unitaires et d'intégration
- [ ] Mise en place du CI/CD

## Documentation officielle

- [Java](https://dev.java/learn/)
- [Spring Boot](https://docs.spring.io/spring-boot/)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- [Spring Security](https://docs.spring.io/spring-security/reference/)
- [PostgreSQL](https://www.postgresql.org/docs/)
- [Flyway](https://documentation.red-gate.com/flyway)
- [Apache Maven](https://maven.apache.org/guides/)
- [JUnit](https://junit.org/)
- [Mockito](https://site.mockito.org/)

---

Projet CoWork'Space — Bachelor 3 Web — La Plateforme_ — 2026/2027
