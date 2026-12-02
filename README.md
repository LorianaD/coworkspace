# CoWork'Space

## Présentation du projet

CoWork'Space est une application web de réservation
de postes de travail et de salles de réunion au sein
d'un espace de coworking.

Ce projet est réalisé en équipe de trois personnes,
sur une durée de deux semaines, dans le cadre de
la formation à La Plateforme_.

## Contexte

CoWork'Space dispose de :

- 50 postes de travail en open space ;
- 4 salles de réunion ;
- 80 membres.

La gestion actuelle des réservations via Excel génère
des conflits de réservation.

L'objectif est de concevoir et développer un MVP
fonctionnel permettant aux membres de réserver
leurs espaces de travail en autonomie.

## Fonctionnalités

### Authentification

- Inscription et connexion
- Validation de l'adresse email
- Gestion du profil utilisateur
- Réinitialisation du mot de passe

### Visualisation des espaces

- Visualisation des espaces sur un plan
- Affichage du statut des salles
- Consultation des équipements
- Affichage de la capacité des espaces

### Réservations

- Recherche et filtrage des espaces
- Calendrier hebdomadaire des disponibilités
- Création, modification et annulation
- Réservations récurrentes
- Historique des réservations
- Gestion des événements privés et non privés

### Administration

- Gestion des espaces et des équipements
- Gestion des membres
- Validation manuelle des inscriptions
- Tableau de bord et statistiques d'occupation

### Notifications

- Confirmation de réservation par email
- Rappel 24 heures avant la réservation
- Notification d'annulation

### Fonctionnalités transverses

- Recherche globale
- Export PDF des réservations
- Interface responsive

## Stack technique

| Partie | Technologie |
| --- | --- |
| Frontend | Angular, TypeScript |
| Backend | Java 25, Spring Boot 4.2 |
| Base de données | PostgreSQL 18 |
| ORM | Spring Data JPA, Hibernate |
| Migrations | Flyway |
| Sécurité | Spring Security |
| Gestion des dépendances frontend | npm |
| Gestion des dépendances backend | Maven |
| Serveur web frontend | Nginx |
| Conteneurisation | Docker |
| Orchestration | Docker Compose |
| Tests backend | JUnit, Spring Boot Test |
| Versionnement | Git, GitHub |

## Architecture

L'application repose sur une architecture séparant
le frontend et le backend, avec une API REST
et une base de données relationnelle.

Le projet est organisé sous la forme d'un monorepo :

- `frontend/` : application Angular ;
- `backend/` : API REST Spring Boot ;
- `docs/` : documentation du projet ;
- `compose.yaml` : orchestration des services Docker ;
- `.env.docker.example` : modèle de configuration Docker.

L'environnement Docker repose sur trois services :

- `frontend` : Angular servi par Nginx ;
- `backend` : application Spring Boot ;
- `database` : base de données PostgreSQL.

Les services communiquent au sein d'un réseau Docker
dédié. Les données PostgreSQL sont conservées dans
un volume persistant.

### Architecture backend

Le backend repose sur les principes du Domain-Driven
Design (DDD) et de la Clean Architecture.

Il est organisé en quatre couches principales :

```text
com.coworkspace.backend/
├── application/
├── domain/
├── infrastructure/
├── presentation/
└── BackendApplication.java
```

- `domain` : entités et règles métier ;
- `application` : cas d'utilisation et orchestration métier ;
- `infrastructure` : persistance et services techniques ;
- `presentation` : exposition de l'API REST.

La structure initiale est en place. Les modules métier
seront implémentés progressivement en respectant
la séparation des responsabilités et l'indépendance
du domaine.

## Documentation

La documentation du projet est disponible dans
le dossier [docs](./docs/README.md).

## Installation

### Prérequis

- Git
- Docker Desktop ou Docker Engine avec Docker Compose

### Cloner le projet

```bash
git clone <URL_DU_DEPOT>
cd coworkspace
```

### Configurer les variables d'environnement

Créer un fichier `.env.docker` à partir du fichier
`.env.docker.example`.

Sous Windows (CMD / Cmder) :

```bash
copy .env.docker.example .env.docker
```

Sous Linux / macOS :

```bash
cp .env.docker.example .env.docker
```

Renseigner les variables d'environnement nécessaires,
notamment `DB_PASSWORD`, dans le fichier `.env.docker`.

Ce fichier contient des informations sensibles et
ne doit jamais être versionné sur GitHub.

### Vérifier la configuration Docker

```bash
docker compose --env-file .env.docker config --quiet
```

## Lancement du projet

Toutes les commandes Docker Compose doivent être
exécutées depuis la racine du projet.

### Construire et démarrer les services

```bash
docker compose --env-file .env.docker up -d --build
```

### Accéder aux services

| Service | Adresse | Port interne |
| --- | --- | --- |
| Frontend | http://localhost:4200 | 80 |
| Backend | http://localhost:8080 | 8080 |
| PostgreSQL | localhost:5433 | 5432 |

### Vérifier l'état des conteneurs

```bash
docker compose --env-file .env.docker ps -a
```

### Consulter les logs

Tous les services :

```bash
docker compose --env-file .env.docker logs -f
```

Backend :

```bash
docker compose --env-file .env.docker logs -f backend
```

Frontend :

```bash
docker compose --env-file .env.docker logs -f frontend
```

Base de données :

```bash
docker compose --env-file .env.docker logs -f database
```

### Accéder à PostgreSQL

```bash
docker compose --env-file .env.docker exec database psql -U coworkspace -d coworkspace
```

Afficher les tables :

```sql
\dt
```

Quitter PostgreSQL :

```sql
\q
```

### Reconstruire les images

```bash
docker compose --env-file .env.docker build
```

### Arrêter les services

```bash
docker compose --env-file .env.docker stop
```

### Redémarrer les services

```bash
docker compose --env-file .env.docker start
```

### Supprimer les conteneurs et le réseau

```bash
docker compose --env-file .env.docker down
```

Les données PostgreSQL sont conservées dans le volume
Docker.

Attention : l'option `down -v` supprime également
les volumes associés au projet et leurs données.

## Tests

Le projet dispose d'une intégration continue (CI)
configurée avec GitHub Actions.

### Backend

Les tests backend sont exécutés avec Maven,
JUnit et Spring Boot Test.

Depuis le dossier `backend/` :

Sous Windows :

```bash
mvnw.cmd test
```

Sous Linux / macOS :

```bash
./mvnw test
```

### Frontend

Les tests frontend sont exécutés depuis le dossier
`frontend/`.

```bash
npm ci
npm test
```

Vérification de la compilation :

```bash
npm run build
```

### Intégration continue

Les workflows GitHub Actions sont disponibles dans
le dossier `.github/workflows/` :

- `ci.yml` : orchestration des pipelines ;
- `backend-tests.yml` : tests Maven et PostgreSQL ;
- `frontend-tests.yml` : tests et compilation Angular.

Les pipelines permettent de vérifier automatiquement
le bon fonctionnement du projet.

Les tests métier et fonctionnels seront enrichis
au fur et à mesure du développement.

## Équipe

- Mahela Mahosiarinosy
- Loriana Diano
- Raoul Padovani

## Gestion du projet

- GitHub : versionnement du code source
- Trello : organisation et suivi des tâches
- Figma / FigJam : conception et collaboration
- Google Chat : communication de l'équipe

## État du projet

Projet en cours de conception et de développement.

### Initialisation technique

- [x] Initialisation du dépôt GitHub
- [x] Initialisation du backend Spring Boot
- [x] Initialisation du frontend Angular
- [x] Configuration de PostgreSQL
- [x] Configuration de Flyway
- [x] Mise en place de la structure Clean Architecture
- [x] Configuration de la CI backend
- [x] Configuration de la CI frontend
- [x] Validation des pipelines GitHub Actions
- [x] Dockerisation du backend
- [x] Dockerisation du frontend
- [x] Configuration de Docker Compose
- [x] Validation de l'environnement Docker

### Développement métier

- [ ] Création des modules métier
- [ ] Création des entités du domaine
- [ ] Création des entités de persistance
- [ ] Création des migrations Flyway
- [ ] Implémentation des repositories
- [ ] Implémentation des cas d'utilisation
- [ ] Développement des endpoints REST
- [ ] Implémentation de l'authentification
- [ ] Développement des interfaces Angular
- [ ] Connexion du frontend au backend
- [ ] Tests unitaires métier
- [ ] Tests d'intégration
- [ ] Tests fonctionnels

### Livraison et déploiement

- [ ] Automatisation de la construction des images Docker
- [ ] Publication des images Docker
- [ ] Configuration de la CD
- [ ] Déploiement de l'application
