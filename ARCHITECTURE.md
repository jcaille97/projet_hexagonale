# Architecture Hexagonale - SimpleCash

## Résumé de la refactorisation

Le projet a été refactorisé avec succès vers une **architecture hexagonale (Ports & Adapters)** tout en conservant :
- ✅ Les endpoints REST identiques
- ✅ Les DTOs inchangés
- ✅ Le comportement fonctionnel préservé
- ✅ Pas de nouveaux patterns (CQRS, events, etc.)

## Structure du projet

```
src/main/java/org/formation/simplecash/
│
├── domain/                          # Cœur métier (AUCUNE dépendance Spring/JPA)
│   ├── Client.java
│   ├── Conseiller.java
│   ├── CompteCourant.java
│   └── CompteEpargne.java
│
├── application/                     # Logique applicative
│   ├── port/
│   │   ├── in/                      # Use cases (contrats vers l'extérieur)
│   │   │   ├── ClientUseCase.java
│   │   │   ├── ConseillerUseCase.java
│   │   │   └── CompteUseCase.java
│   │   └── out/                     # Ports de persistance (interfaces)
│   │       ├── ClientPersistencePort.java
│   │       ├── ConseillerPersistencePort.java
│   │       └── ComptePersistencePort.java
│   └── service/                     # Implémentation des use cases
│       ├── ClientApplicationService.java
│       ├── ConseillerApplicationService.java
│       ├── CompteApplicationService.java
│       ├── ClientMapper.java
│       └── ConseillerMapper.java
│
├── adapter/                         # Adaptateurs (entrée/sortie)
│   ├── in/
│   │   └── web/                     # Adaptateur Web REST (Ports d'entrée)
│   │       ├── ClientController.java
│   │       ├── CompteController.java
│   │       ├── ConseillerController.java
│   │       └── ExceptionHandlerController.java
│   └── out/
│       └── persistence/             # Adaptateur JPA/Hibernate (Ports de sortie)
│           ├── ClientJpaEntity.java
│           ├── ConseillerJpaEntity.java
│           ├── CompteCourantJpaEntity.java
│           ├── CompteEpargneJpaEntity.java
│           ├── ClientJpaRepository.java
│           ├── ConseillerJpaRepository.java
│           ├── CompteCourantJpaRepository.java
│           ├── CompteEpargneJpaRepository.java
│           ├── ClientJpaMapper.java
│           ├── ConseillerJpaMapper.java
│           ├── CompteJpaMapper.java
│           ├── ClientPersistenceAdapter.java
│           ├── ConseillerPersistenceAdapter.java
│           └── ComptePersistenceAdapter.java
│
├── config/                          # Configuration Spring
│   └── ApplicationConfig.java        # Wiring des beans et dépendances
│
├── dto/                             # Data Transfer Objects (inchangés)
│   ├── ClientCreateDto.java
│   ├── ClientUpdateDto.java
│   ├── ClientDto.java
│   ├── ConseillerCreateDto.java
│   ├── ConseillerDto.java
│   ├── OperationMontantDto.java
│   └── VirementDto.java
│
└── SimpleCashApplication.java       # Point d'entrée Spring Boot
```

## Correspondance : Ancien → Nouveau

| Ancien | Nouveau | Rôle |
|--------|---------|------|
| `service/ClientService` | `application/port/in/ClientUseCase` | Contrat du use case |
| `service/ClientServiceImpl` | `application/service/ClientApplicationService` | Implémentation du use case |
| `repository/ClientRepository` | `adapter/out/persistence/ClientJpaRepository` | Accès JPA |
| `entity/Client` | `domain/Client` | Domain model (pur métier) |
| `entity/Client` (JPA) | `adapter/out/persistence/ClientJpaEntity` | Entité JPA |
| `mapper/ClientMapper` | `application/service/ClientMapper` | Mapping domain → DTO |
| (nouveau) | `adapter/out/persistence/ClientJpaMapper` | Mapping domain ↔ JPA |
| `controller/ClientController` | `adapter/in/web/ClientController` | Adaptateur REST |

## Points clés de l'architecture

### 1. Domain (Pure Business Logic)
- **Aucune dépendance** Spring ou JPA
- Contient uniquement la logique métier
- Immutabilité encouragée pour les identifiants
- Factory methods pour la création

### 2. Application (Use Cases)
- **Ports d'entrée** : interfaces des use cases
- **Ports de sortie** : interfaces de persistance
- **Services applicatifs** : implémentations des use cases
- Orchestration de la logique métier

### 3. Adapters (Intégration Technique)
- **Adapter IN/WEB** : REST controllers
- **Adapter OUT/PERSISTENCE** : JPA repositories + mappers
- Isolation de Spring/JPA

### 4. Configuration (Wiring)
- **ApplicationConfig** : Wiring des beans Spring
- Injection de dépendances explicite

## Flux de données

```
Request HTTP
    ↓
Controller (adapter/in/web)
    ↓
UseCase (port/in)
    ↓
ApplicationService (application/service)
    ↓
Domain Model (domain/) ← Logique métier
    ↓
PersistencePort (port/out)
    ↓
PersistenceAdapter (adapter/out/persistence)
    ↓
JpaRepository + JpaEntity
    ↓
Database
```

## Mappers

### ClientMapper (application/service)
- Mappe `domain.Client` → `dto.ClientDto`
- Mappe `dto.ClientUpdateDto` → `domain.Client`

### ClientJpaMapper (adapter/out/persistence)
- Mappe `domain.Client` ↔ `adapter.out.persistence.ClientJpaEntity`
- Gère les sous-entités (CompteCourant, CompteEpargne)

## Compilation et Exécution

✅ **Compilation** :
```bash
mvn clean compile
```

✅ **Build** :
```bash
mvn clean package
```

✅ **Démarrage** :
```bash
java -jar target/SimpleCash-0.0.1-SNAPSHOT.jar
```

## Avantages de cette architecture

1. **Indépendance du framework** : Le domaine ne dépend pas de Spring/JPA
2. **Testabilité** : Facile de tester la logique métier sans Spring
3. **Flexibilité** : Changement de technologie de persistance sans impact sur le domaine
4. **Clarté** : Séparation explicite des responsabilités
5. **Évolutivité** : Ajout de nouveaux adaptateurs sans modifications du domaine

## Endpoints REST (Inchangés)

- `POST /api/clients` - Créer un client
- `GET /api/clients/{id}` - Récupérer un client
- `PATCH /api/clients/{id}` - Modifier un client
- `DELETE /api/clients/{id}` - Supprimer un client
- `POST /api/conseillers` - Créer un conseiller
- `DELETE /api/conseillers/{id}` - Supprimer un conseiller
- `GET /api/conseillers/{id}/clients` - Récupérer les clients d'un conseiller
- `GET /api/comptes/courant/{id}/solde` - Récupérer le solde d'un compte courant
- `GET /api/comptes/epargne/{id}/solde` - Récupérer le solde d'un compte épargne
- `POST /api/comptes/courant/{id}/credit` - Créditer un compte courant
- `POST /api/comptes/courant/{id}/debit` - Débiter un compte courant
- `POST /api/comptes/epargne/{id}/credit` - Créditer un compte épargne
- `POST /api/comptes/epargne/{id}/debit` - Débiter un compte épargne
- `POST /api/comptes/courant/virement` - Effectuer un virement

