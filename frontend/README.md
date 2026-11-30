
# CoWork'Space — Frontend

## 1. Présentation

Le frontend de CoWork'Space est une application web développée avec Angular et TypeScript.

Cette documentation définit l'architecture du projet, les conventions de nommage et les bonnes pratiques de développement à respecter par l'ensemble de l'équipe afin de garantir un code cohérent, maintenable et évolutif.

## 2. Stack technique

| Technologie | Version / Utilisation |
|---|---|
| Angular CLI | 22.0.6 |
| Node.js | 24.15.0 |
| npm | 11.12.1 |
| TypeScript | Langage de développement |
| CSS | Mise en forme |
| Angular Router | Navigation |
| Standalone Components | Architecture des composants |
| Prettier | Formatage du code |
| Git / GitHub | Gestion de versions |

## 3. Installation et démarrage

### Installer les dépendances

Depuis la racine du projet :

```bash
cd frontend
npm ci
```

### Démarrer le serveur de développement

```bash
ng serve --open
```

L'application est accessible à l'adresse :

http://localhost:4200/

Le serveur recharge automatiquement l'application lorsque les fichiers sources sont modifiés.

### Compiler le projet

```bash
ng build
```

Les fichiers compilés sont générés dans le dossier `dist/`.

### Exécuter les tests

```bash
ng test
```

### Formater le code

```bash
npx prettier --write src
```

## 4. Architecture du projet

Le projet utilise une architecture organisée par fonctionnalités (Feature-Based Architecture), complétée par des dossiers dédiés aux éléments transversaux et réutilisables.

```text
frontend/
├── public/
├── src/
│   ├── app/
│   │   ├── core/
│   │   │   ├── guards/
│   │   │   ├── interceptors/
│   │   │   └── services/
│   │   │
│   │   ├── features/
│   │   │   ├── auth/
│   │   │   ├── home/
│   │   │   └── profile/
│   │   │
│   │   ├── layouts/
│   │   │   ├── dashboard-layout/
│   │   │   └── public-layout/
│   │   │
│   │   ├── shared/
│   │   │   ├── components/
│   │   │   ├── directives/
│   │   │   ├── models/
│   │   │   ├── pipes/
│   │   │   └── utils/
│   │   │
│   │   ├── app.component.ts
│   │   ├── app.component.html
│   │   ├── app.component.css
│   │   ├── app.component.spec.ts
│   │   ├── app.config.ts
│   │   └── app.routes.ts
│   │
│   ├── index.html
│   ├── main.ts
│   └── styles.css
│
├── .editorconfig
├── .gitignore
├── .prettierrc
├── angular.json
├── package.json
├── package-lock.json
├── tsconfig.json
└── README.md
```

Cette architecture pourra évoluer en fonction des besoins fonctionnels et de la maquette.

## 5. Rôle des dossiers

### core/

Contient les éléments techniques transversaux nécessaires au fonctionnement global de l'application.

| Dossier | Responsabilité |
|---|---|
| guards/ | Contrôle de l'accès aux routes |
| interceptors/ | Interception des requêtes et réponses HTTP |
| services/ | Services globaux et transversaux |

Exemples :

- Gestion de la session utilisateur.
- Interception des erreurs HTTP.
- Gestion de l'authentification.
- Contrôle des accès.

Les services spécifiques à une fonctionnalité doivent rester dans le dossier de cette fonctionnalité.

### features/

Contient les fonctionnalités métier de l'application.

Chaque fonctionnalité possède son propre dossier et peut contenir ses pages, composants, services, modèles et routes.

Exemple d'organisation :

```text
features/
└── reservations/
    ├── pages/
    │   ├── reservation-list/
    │   └── reservation-detail/
    ├── components/
    ├── services/
    ├── models/
    └── reservations.routes.ts
```

Les sous-dossiers sont créés uniquement lorsqu'ils sont nécessaires.

### layouts/

Contient les structures générales des pages.

- `public-layout/` : structure des pages publiques.
- `dashboard-layout/` : structure des pages de l'espace connecté.

Un layout peut contenir un header, un footer, une sidebar et un emplacement pour afficher les pages enfants.

### shared/

Contient les éléments génériques et réutilisables dans plusieurs fonctionnalités.

| Dossier | Responsabilité |
|---|---|
| components/ | Composants graphiques réutilisables |
| directives/ | Directives personnalisées |
| models/ | Interfaces et types partagés |
| pipes/ | Transformation des données affichées |
| utils/ | Fonctions utilitaires |

Exemples de composants partagés :

- Button
- Input
- Card
- Modal
- Badge
- Spinner
- Pagination

Les éléments de `shared/` ne doivent pas dépendre d'une fonctionnalité métier particulière.

### public/

Contient les ressources statiques accessibles publiquement.

Exemples :

- Images
- Logos
- Icônes
- Polices
- Favicon

### styles.css

Contient les styles globaux de l'application :

- Variables CSS.
- Couleurs du design system.
- Typographie.
- Reset CSS.
- Styles généraux.

Les styles propres à un composant restent dans son fichier CSS.

## 6. Conventions de nommage

Le projet utilise la convention de nommage Angular 2016, avec des suffixes permettant d'identifier le rôle des fichiers.

### Fichiers et dossiers

Les noms sont écrits en anglais et en kebab-case.

| Type | Exemple |
|---|---|
| Dossier | reservation-list/ |
| Composant | reservation-card.component.ts |
| Template | reservation-card.component.html |
| Style | reservation-card.component.css |
| Test | reservation-card.component.spec.ts |
| Service | reservation.service.ts |
| Interface | reservation.model.ts |
| Guard | auth.guard.ts |
| Interceptor | auth.interceptor.ts |
| Pipe | date-format.pipe.ts |
| Routes | reservations.routes.ts |

### Classes, interfaces et types

Utiliser le PascalCase.

```typescript
export class ReservationCardComponent {}

export class ReservationService {}

export interface Reservation {}

export type ReservationStatus = 'pending' | 'confirmed' | 'cancelled';
```

### Variables, propriétés et fonctions

Utiliser le camelCase.

```typescript
const reservationId = 1;

const reservationList = [];

function getReservations() {}

function createReservation() {}

function cancelReservation() {}
```

### Constantes globales

Utiliser le UPPER_SNAKE_CASE pour les constantes de configuration.

```typescript
const API_URL = 'http://localhost:8080/api';

const MAX_RESERVATIONS = 10;
```

### Sélecteurs Angular

Utiliser le préfixe `app-` suivi du nom du composant en kebab-case.

```typescript
selector: 'app-reservation-card'
```

Utilisation dans un template :

```html
<app-reservation-card></app-reservation-card>
```

### Langue

- Code source : anglais.
- Noms des fichiers : anglais.
- Noms des variables et fonctions : anglais.
- Documentation : français.
- Interface utilisateur : français.
- Messages de commit : anglais.

## 7. Génération des fichiers avec Angular CLI

Toutes les commandes Angular doivent être exécutées depuis le dossier `frontend/`.

```bash
cd frontend
```

Pour utiliser les conventions du projet, préciser les suffixes lorsque cela est nécessaire.

### Créer une page

Une page Angular est un composant associé à une route.

```bash
ng generate component features/reservations/pages/reservation-list --type=component
```

Version courte :

```bash
ng g c features/reservations/pages/reservation-list --type=component
```

Résultat :

```text
reservation-list/
├── reservation-list.component.ts
├── reservation-list.component.html
├── reservation-list.component.css
└── reservation-list.component.spec.ts
```

### Créer un composant métier

```bash
ng g c features/reservations/components/reservation-card --type=component
```

Ce composant appartient uniquement à la fonctionnalité `reservations`.

### Créer un composant partagé

```bash
ng g c shared/components/button --type=component
```

Ce composant pourra être utilisé dans plusieurs fonctionnalités.

### Créer un layout

```bash
ng g c layouts/public-layout --type=component
```

### Créer un service global

```bash
ng g s core/services/auth --type=service
```

### Créer un service métier

```bash
ng g s features/reservations/services/reservation --type=service
```

### Créer une interface métier

```bash
ng g interface features/reservations/models/reservation model
```

Résultat :

```text
reservation.model.ts
```

### Créer une interface partagée

```bash
ng g interface shared/models/user model
```

### Créer un guard

```bash
ng g guard core/guards/auth
```

### Créer un interceptor

```bash
ng g interceptor core/interceptors/auth
```

### Créer une directive

```bash
ng g directive shared/directives/autofocus --type=directive
```

### Créer un pipe

```bash
ng g pipe shared/pipes/date-format --type=pipe
```

### Aperçu avant génération

L'option `--dry-run` permet de visualiser les fichiers qui seront générés sans les créer.

```bash
ng g c shared/components/card --type=component --dry-run
```

## 8. Structure d'un composant Angular

Chaque composant possède des fichiers séparés pour le TypeScript, le HTML, le CSS et les tests.

### TypeScript

`reservation-card.component.ts`

```typescript
import { Component, input, output } from '@angular/core';
import type { Reservation } from '../../models/reservation.model';

@Component({
  selector: 'app-reservation-card',
  standalone: true,
  imports: [],
  templateUrl: './reservation-card.component.html',
  styleUrl: './reservation-card.component.css',
})
export class ReservationCardComponent {
  readonly reservation = input.required<Reservation>();

  readonly selected = output<number>();

  selectReservation(): void {
    this.selected.emit(this.reservation().id);
  }
}
```

### HTML

`reservation-card.component.html`

```html
<article class="reservation-card">
  <h2>{{ reservation().title }}</h2>

  <button type="button" (click)="selectReservation()">
    Voir la réservation
  </button>
</article>
```

### CSS

`reservation-card.component.css`

```css
.reservation-card {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  padding: 1rem;
  border-radius: 0.5rem;
}
```

### Interface

`reservation.model.ts`

```typescript
export interface Reservation {
  id: number;
  title: string;
}
```

Les interfaces présentées dans cette documentation sont des exemples pédagogiques. Les véritables modèles seront définis selon les besoins métier et le contrat de l'API.

## 9. Gestion des données

Les composants sont principalement responsables de l'affichage et des interactions utilisateur.

Les services sont responsables de la récupération et du traitement des données nécessaires au frontend.

### Exemple de service

`reservation.service.ts`

```typescript
import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import type { Observable } from 'rxjs';
import type { Reservation } from '../models/reservation.model';

@Injectable({
  providedIn: 'root',
})
export class ReservationService {
  private readonly http = inject(HttpClient);

  private readonly apiUrl = '/api/reservations';

  getReservations(): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(this.apiUrl);
  }

  getReservationById(id: number): Observable<Reservation> {
    return this.http.get<Reservation>(`${this.apiUrl}/${id}`);
  }
}
```

Pour utiliser HttpClient, ajouter `provideHttpClient()` dans les providers de `app.config.ts`, sans supprimer les providers existants.

```typescript
import { provideHttpClient } from '@angular/common/http';
```

Les URL de l'API doivent être centralisées dans la configuration du projet. Une configuration de proxy ou une URL d'API adaptée sera nécessaire pour communiquer avec le backend.

Les règles métier critiques, les autorisations et les validations de sécurité doivent être appliquées par le backend.

## 10. Gestion des routes

Les routes principales sont déclarées dans `app.routes.ts`.

Utiliser le lazy loading pour charger les pages uniquement lorsqu'elles sont nécessaires.

```typescript
import type { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: 'reservations',
    loadComponent: () =>
      import(
        './features/reservations/pages/reservation-list/reservation-list.component'
      ).then((m) => m.ReservationListComponent),
  },
];
```

Le composant racine ou le layout concerné doit importer `RouterOutlet` et contenir :

```html
<router-outlet></router-outlet>
```

Les routes privées seront protégées par des guards.

Les guards frontend ne remplacent pas les contrôles d'autorisation du backend.

## 11. Gestion des fichiers index.ts

Les fichiers `index.ts`, également appelés barrel files, permettent de centraliser les exports publics d'un dossier.

Exemple :

```text
shared/
└── components/
    ├── button/
    ├── card/
    └── index.ts
```

`index.ts`

```typescript
export * from './button/button.component';
export * from './card/card.component';
```

Ils doivent être utilisés uniquement lorsqu'ils simplifient réellement les imports.

Éviter les exports inutiles et les dépendances circulaires.

Les dossiers temporairement vides peuvent contenir un fichier `.gitkeep` afin d'être conservés dans Git.

Supprimer le `.gitkeep` lorsque le dossier contient de véritables fichiers sources.

## 12. Bonnes pratiques de développement

### Organisation du code

- Respecter l'architecture définie.
- Organiser les fichiers par fonctionnalité.
- Séparer les responsabilités.
- Éviter les composants trop volumineux.
- Réutiliser les composants partagés.
- Ne pas créer de fichiers ou dossiers inutiles.

### TypeScript

- Utiliser des types explicites lorsque cela améliore la lisibilité.
- Éviter le type `any`.
- Utiliser des interfaces pour les structures de données.
- Utiliser `readonly` lorsque la propriété ne doit pas être réassignée.
- Privilégier `const` à `let` lorsque cela est possible.

### Angular

- Utiliser les Standalone Components.
- Utiliser `inject()` pour l'injection de dépendances.
- Privilégier `input()` et `output()` pour les nouveaux composants.
- Utiliser les Signals pour les états réactifs locaux lorsque cela est pertinent.
- Utiliser `@if`, `@for` et `@switch` dans les templates.
- Utiliser le lazy loading pour les pages.
- Séparer les appels HTTP de la logique d'affichage.
- Nettoyer les abonnements RxJS lorsque cela est nécessaire.

### HTML et accessibilité

- Utiliser des balises HTML sémantiques.
- Associer les labels aux champs de formulaire.
- Renseigner les textes alternatifs des images utiles.
- Garantir la navigation au clavier.
- Respecter les contrastes de couleurs.
- Prévoir les états de chargement, d'erreur et de succès.

### CSS

- Respecter le design system.
- Utiliser les variables CSS.
- Éviter les styles dupliqués.
- Privilégier Flexbox et CSS Grid.
- Concevoir des interfaces responsives.
- Éviter l'utilisation excessive de `!important`.

### Sécurité

- Ne jamais stocker de secrets dans le frontend.
- Ne jamais publier de clés privées ou de mots de passe.
- Ne pas considérer les variables frontend comme confidentielles.
- Ne pas faire confiance uniquement aux validations frontend.
- Ne pas afficher de données sensibles dans les logs.

## 13. Gestion de Git

Le frontend et le backend appartiennent au même dépôt Git.

Les fichiers `.gitignore` et `.gitattributes` situés à la racine définissent les règles communes du projet.

Ne pas versionner :

- node_modules/
- dist/
- Les caches.
- Les fichiers .env confidentiels.
- Les fichiers temporaires.
- Les logs.

Le fichier `package-lock.json` doit être versionné.

### Créer une branche

```bash
git switch -c feat/frontend-reservations
```

### Ajouter les modifications

```bash
git add frontend/
```

Cette commande est à exécuter depuis la racine du dépôt.

### Créer un commit

Les messages de commit suivent la convention Conventional Commits.

```bash
git commit -m "feat(frontend): add reservation list page"
```

| Préfixe | Utilisation |
|---|---|
| feat | Nouvelle fonctionnalité |
| fix | Correction d'un bug |
| docs | Documentation |
| style | Formatage ou styles visuels |
| refactor | Réorganisation du code |
| test | Ajout ou modification des tests |
| chore | Maintenance et configuration |
| ci | Intégration et déploiement continus |

### Publier une branche

```bash
git push -u origin feat/frontend-reservations
```

Créer ensuite une Pull Request pour proposer l'intégration des modifications dans la branche principale.

## 14. Vérifications avant publication

Avant de proposer une Pull Request :

```bash
ng build
```

```bash
ng test --watch=false
```

```bash
npx prettier --check src
```

Depuis la racine du dépôt :

```bash
git diff --check
git status
```

S'assurer que :

- Le projet compile.
- Les tests passent.
- Le code respecte les conventions.
- Aucun fichier confidentiel n'est versionné.
- Les fonctionnalités modifiées ont été vérifiées.
- La documentation est à jour si nécessaire.

## 15. Ressources

- Angular : https://angular.dev/
- Angular CLI : https://angular.dev/tools/cli
- TypeScript : https://www.typescriptlang.org/
- RxJS : https://rxjs.dev/
- Conventional Commits : https://www.conventionalcommits.org/
