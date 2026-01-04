# Analyse Complète des Classes du Modèle VoyageConnect

## 📋 Table des matières
1. [User](#user)
2. [Role](#role)
3. [Offer](#offer)
4. [Flight](#flight)
5. [Hotel](#hotel)
6. [Circuit](#circuit)
7. [CircuitStep](#circuitstep)
8. [Destination](#destination)
9. [Reservation](#reservation)
10. [Availability](#availability)
11. [Payment](#payment)
12. [Invoice](#invoice)
13. [Review](#review)
14. [Notification](#notification)
15. [Promotion](#promotion)
16. [Diagramme des Relations](#diagramme-des-relations)

---

## 1. USER
**Table:** `users`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `firstName` | String | NOT NULL, length=100 | Prénom de l'utilisateur |
| `lastName` | String | NOT NULL, length=100 | Nom de l'utilisateur |
| `email` | String | NOT NULL, UNIQUE, length=255 | Email unique pour authentification |
| `passwordHash` | String | NOT NULL, length=255 | Mot de passe hashé avec BCrypt |
| `enabled` | boolean | NOT NULL, default=true | Statut du compte (activé/désactivé) |
| `createdAt` | Date | NOT NULL, TIMESTAMP | Date de création du compte |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-MANY** | Role | N:N | Table de liaison: `user_roles` |
| **ONE-TO-MANY** | Reservation | 1:N | `mappedBy="user"`, CASCADE, orphanRemoval |
| **ONE-TO-MANY** | Review | 1:N | `mappedBy="user"`, CASCADE, orphanRemoval |
| **ONE-TO-MANY** | Notification | 1:N | `mappedBy="user"`, CASCADE, orphanRemoval |
| **ONE-TO-MANY** | Payment | 1:N | Implicite via Payment |
| **ONE-TO-MANY** | Invoice | 1:N | Implicite via Invoice |

---

## 2. ROLE
**Table:** `roles`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `name` | String | NOT NULL, UNIQUE, length=50 | Nom du rôle (CLIENT, ADMIN, etc.) |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-MANY** | User | N:N | Inverse de User.roles, `mappedBy="roles"` |

---

## 3. OFFER
**Table:** `offers`  
**Type:** Classe abstraite / Classe parent (SINGLE_TABLE inheritance)  
**Discriminateur:** `offer_type` (FLIGHT, HOTEL, CIRCUIT)

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `offer_type` | String | DISCRIMINATOR | Type d'offre (FLIGHT, HOTEL, CIRCUIT) |
| `title` | String | NOT NULL, length=255 | Titre de l'offre |
| `description` | String | LOB (LONGTEXT) | Description détaillée |
| `basePrice` | Double | NOT NULL, precision=10, scale=2 | Prix de base (format: 99999999.99) |
| `imageUrl` | String | length=500 | URL de l'image de présentation |
| `active` | boolean | NOT NULL, default=true | Offre active ou inactive |
| `createdAt` | Date | NOT NULL, TIMESTAMP, updatable=false | Date de création |
| `updatedAt` | Date | TIMESTAMP | Date de dernière modification |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | Destination | N:1 | `@JoinColumn(destination_id)`, NOT NULL, LAZY |
| **ONE-TO-MANY** | Availability | 1:N | `mappedBy="offer"`, CASCADE, orphanRemoval |
| **ONE-TO-MANY** | Reservation | 1:N | `mappedBy="offer"`, CASCADE, orphanRemoval |
| **ONE-TO-MANY** | Review | 1:N | `mappedBy="offer"`, CASCADE, orphanRemoval |
| **ONE-TO-MANY** | Hotel | 1:N | `mappedBy="offer"`, LAZY |
| **ONE-TO-MANY** | Circuit | 1:N | `mappedBy="offer"`, LAZY |
| **ONE-TO-MANY** | Flight | 1:N | `mappedBy="offer"`, LAZY |

---

## 4. FLIGHT
**Table:** `offers` (héritage SINGLE_TABLE)  
**Type:** Sous-classe de Offer  
**Discriminateur:** `offer_type = "FLIGHT"`

### Attributs spécifiques
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK (hérité) | ID du vol |
| `airline` | String | length=100 | Compagnie aérienne (ex: Royal Air Maroc) |
| `flightNumber` | String | length=20 | Numéro du vol (ex: AT123) |
| `departureTime` | Date | TIMESTAMP | Heure de départ |
| `arrivalTime` | Date | TIMESTAMP | Heure d'arrivée |
| `departureAirport` | String | length=100 | Aéroport de départ (ex: CDG Paris) |
| `arrivalAirport` | String | length=100 | Aéroport d'arrivée (ex: CMN Casablanca) |
| `flightClass` | FlightClass | ENUM (STRING) | Classe du vol (ECONOMY, BUSINESS, FIRST_CLASS) |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | Offer | N:1 | `@JoinColumn(offer_id)`, LAZY |

---

## 5. HOTEL
**Table:** `offers` (héritage SINGLE_TABLE)  
**Type:** Sous-classe de Offer  
**Discriminateur:** `offer_type = "HOTEL"`

### Attributs spécifiques
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK (hérité) | ID de l'hôtel |
| `hotelName` | String | length=255 | Nom de l'hôtel |
| `stars` | Integer | | Nombre d'étoiles (1-5) |
| `address` | String | length=500 | Adresse de l'hôtel |
| `amenities` | String | LOB (LONGTEXT) | Équipements en format JSON |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | Offer | N:1 | `@JoinColumn(offer_id)`, LAZY |

---

## 6. CIRCUIT
**Table:** `offers` (héritage SINGLE_TABLE)  
**Type:** Sous-classe de Offer  
**Discriminateur:** `offer_type = "CIRCUIT"`

### Attributs spécifiques
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK (hérité) | ID du circuit |
| `durationDays` | Integer | | Durée en jours (ex: 7 jours / 6 nuits) |
| `difficulty` | String | length=50 | Niveau de difficulté (EASY, MODERATE, DIFFICULT) |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **ONE-TO-MANY** | CircuitStep | 1:N | `mappedBy="circuit"`, CASCADE, orphanRemoval, OrderBy dayNumber ASC |
| **MANY-TO-ONE** | Offer | N:1 | `@JoinColumn(offer_id)`, LAZY |

---

## 7. CIRCUITSTEP
**Table:** `circuit_steps`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `dayNumber` | Integer | NOT NULL | Numéro du jour (1, 2, 3, ...) |
| `location` | String | NOT NULL, length=255 | Lieu visité (ex: Paris, Tour Eiffel) |
| `description` | String | LOB | Programme détaillé de la journée |
| `accommodation` | String | length=255 | Hébergement (ex: Hôtel 4★ centre-ville) |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | Circuit | N:1 | `@JoinColumn(circuit_id)`, NOT NULL, LAZY |

---

## 8. DESTINATION
**Table:** `destinations`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `country` | String | NOT NULL, length=100 | Pays |
| `city` | String | NOT NULL, length=100 | Ville |
| `region` | String | length=100 | Région |
| `description` | String | LOB (LONGTEXT) | Description détaillée |
| `imageUrl` | String | length=500 | URL de l'image |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **ONE-TO-MANY** | Offer | 1:N | `mappedBy="destination"`, CASCADE, orphanRemoval |

---

## 9. RESERVATION
**Table:** `reservations`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `bookingDate` | Date | NOT NULL, TIMESTAMP, updatable=false | Date de réservation |
| `startDate` | Date | NOT NULL, DATE | Date de début du voyage |
| `endDate` | Date | DATE | Date de fin du voyage (nullable pour vol simple) |
| `numberOfPersons` | Integer | NOT NULL, default=1 | Nombre de personnes |
| `totalAmount` | Double | NOT NULL, precision=10, scale=2 | Montant total |
| `status` | ReservationStatus | NOT NULL, ENUM (STRING) | État de la réservation |
| `confirmationNumber` | String | UNIQUE, length=100 | Numéro de confirmation (ex: VGC-A1B2C3D4-E5F6) |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | User | N:1 | `@JoinColumn(user_id)`, NOT NULL, LAZY |
| **MANY-TO-ONE** | Offer | N:1 | `@JoinColumn(offer_id)`, NOT NULL, LAZY |
| **ONE-TO-ONE** | Payment | 1:1 | `mappedBy="reservation"`, CASCADE, orphanRemoval |
| **ONE-TO-ONE** | Invoice | 1:1 | `mappedBy="reservation"`, CASCADE, orphanRemoval |
| **ONE-TO-MANY** | Notification | 1:N | `mappedBy="reservation"`, CASCADE, orphanRemoval |

---

## 10. AVAILABILITY
**Table:** `availabilities`  
**Type:** Entité de base  
**Contrainte unique:** `(offer_id, available_date)`

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `availableDate` | Date | NOT NULL, DATE | Date de disponibilité |
| `spotsAvailable` | Integer | NOT NULL | Nombre de places disponibles |
| `spotsTotal` | Integer | NOT NULL | Capacité totale |
| `priceModifier` | Double | precision=10, scale=2, default=0.0 | Modificateur de prix (supplément/réduction) |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | Offer | N:1 | `@JoinColumn(offer_id)`, NOT NULL, LAZY |

---

## 11. PAYMENT
**Table:** `payments`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `paymentDate` | Date | NOT NULL, TIMESTAMP, updatable=false | Date du paiement |
| `amount` | Double | NOT NULL, precision=10, scale=2 | Montant du paiement |
| `method` | PaymentMethod | NOT NULL, ENUM (STRING) | Méthode de paiement |
| `transactionId` | String | UNIQUE, length=255 | ID de transaction fourni par passerelle |
| `status` | PaymentStatus | NOT NULL, ENUM (STRING), default=PENDING | État du paiement |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **ONE-TO-ONE** | Reservation | 1:1 | `@JoinColumn(reservation_id)`, NOT NULL, UNIQUE, LAZY |
| **MANY-TO-ONE** | User | N:1 | `@JoinColumn(user_id)`, NOT NULL, LAZY |
| **ONE-TO-ONE** | Invoice | 1:1 | `mappedBy="payment"`, CASCADE, orphanRemoval |

---

## 12. INVOICE
**Table:** `invoices`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `invoiceNumber` | String | NOT NULL, UNIQUE, length=100 | Numéro de facture (ex: INV-2024-000123) |
| `issueDate` | Date | NOT NULL, TIMESTAMP, updatable=false | Date d'émission |
| `totalAmount` | Double | NOT NULL, precision=10, scale=2 | Montant total TTC |
| `taxAmount` | Double | precision=10, scale=2, default=0.0 | Montant de la TVA (20% Maroc) |
| `pdfUrl` | String | length=500 | URL/chemin du PDF généré |
| `status` | InvoiceStatus | ENUM (STRING), default=GENERATED | État de la facture |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **ONE-TO-ONE** | Reservation | 1:1 | `@JoinColumn(reservation_id)`, NOT NULL, UNIQUE, LAZY |
| **MANY-TO-ONE** | User | N:1 | `@JoinColumn(user_id)`, NOT NULL, LAZY |
| **ONE-TO-ONE** | Payment | 1:1 | `@JoinColumn(payment_id)`, NOT NULL, UNIQUE, LAZY |

---

## 13. REVIEW
**Table:** `reviews`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `rating` | Integer | NOT NULL | Note de 1 à 5 étoiles |
| `comment` | String | LOB | Commentaire de l'avis |
| `createdAt` | Date | NOT NULL, TIMESTAMP, updatable=false | Date de création |
| `verified` | boolean | NOT NULL, default=false | L'utilisateur a effectué ce voyage |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | User | N:1 | `@JoinColumn(user_id)`, NOT NULL, LAZY |
| **MANY-TO-ONE** | Offer | N:1 | `@JoinColumn(offer_id)`, NOT NULL, LAZY |

---

## 14. NOTIFICATION
**Table:** `notifications`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `type` | NotificationType | NOT NULL, ENUM (STRING) | Type de notification (EMAIL, SMS, IN_APP) |
| `subject` | String | NOT NULL, length=255 | Sujet du message |
| `message` | String | NOT NULL, LOB | Contenu du message |
| `sentAt` | Date | NOT NULL, TIMESTAMP, updatable=false | Date d'envoi |
| `isRead` | boolean | NOT NULL, default=false | Notification lue ou non |
| `status` | NotificationStatus | ENUM (STRING), default=PENDING | État de la notification |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| **MANY-TO-ONE** | User | N:1 | `@JoinColumn(user_id)`, NOT NULL, LAZY |
| **MANY-TO-ONE** | Reservation | N:1 | `@JoinColumn(reservation_id)`, nullable, LAZY |

---

## 15. PROMOTION
**Table:** `promotions`  
**Type:** Entité de base

### Attributs
| Attribut | Type | Contraintes | Description |
|----------|------|-----------|-------------|
| `id` | Long | PK, AUTO | Identifiant unique |
| `code` | String | NOT NULL, UNIQUE, length=50 | Code promo (SUMMER2024, WELCOME10) |
| `description` | String | length=255 | Description de la promotion |
| `discountPercentage` | BigDecimal | NOT NULL, precision=5, scale=2 | Pourcentage de réduction (ex: 10.00) |
| `startDate` | Date | NOT NULL, DATE | Date de début |
| `endDate` | Date | NOT NULL, DATE | Date de fin |
| `active` | boolean | NOT NULL, default=true | Promotion active |
| `maxUses` | Integer | | Nombre maximum d'utilisations (null=illimité) |
| `currentUses` | Integer | NOT NULL, default=0 | Nombre d'utilisations actuelles |

### Relations
| Type | Cible | Cardinalité | Description |
|------|-------|-----------|-------------|
| Aucune relation directe | - | - | Promotion autonome, peut être utilisée par n'importe quelle réservation |

---

## 📊 Diagramme des Relations

```
                          ┌─────────────────┐
                          │      ROLE       │
                          │   (roles)       │
                          ├─────────────────┤
                          │ id (PK)         │
                          │ name (UQ)       │
                          └────────┬────────┘
                                   │
                       (MANY-TO-MANY via user_roles)
                                   │
                          ┌────────▼────────┐
                          │      USER       │
                          │    (users)      │
                          ├─────────────────┤
                          │ id (PK)         │
                          │ firstName       │
                          │ lastName        │
                          │ email (UQ)      │
                          │ passwordHash    │
                          │ enabled         │
                          │ createdAt       │
                          └─┬──────┬───┬────┘
                            │      │   │
              (1:N)          │      │   │ (1:N)
              CASCADE        │      │   │ CASCADE
                            │      │   │
              ┌─────────────┘      │   └──────────────────┐
              │                    │                       │
              ▼                    ▼                       ▼
        ┌──────────────┐  ┌──────────────┐  ┌──────────────────┐
        │ RESERVATION  │  │   PAYMENT    │  │   NOTIFICATION   │
        │(reservations)│  │  (payments)  │  │ (notifications)  │
        ├──────────────┤  ├──────────────┤  ├──────────────────┤
        │ id (PK)      │  │ id (PK)      │  │ id (PK)          │
        │ bookingDate  │  │ paymentDate  │  │ type (ENUM)      │
        │ startDate    │  │ amount       │  │ subject          │
        │ endDate      │  │ method (ENUM)│  │ message          │
        │ numberOfPer. │  │ transactionId│  │ sentAt           │
        │ totalAmount  │  │ status (ENUM)│  │ isRead           │
        │ status (ENUM)│  │ user_id (FK) │  │ status (ENUM)    │
        │ confirmation │  │ reservation_ │  │ user_id (FK)     │
        │ user_id (FK) │  │   id (FK,UQ) │  │ reservation_id   │
        │ offer_id (FK)│  └───────┬──────┘  │   (FK)           │
        └────┬─────┬──────────────┼─────────┘                  │
             │     │              │                            │
       (1:N) │     │ (1:1)    (1:1)                            │
       CASCADE│     │ orphan         │                         │
             │     └─────┬──────────┘                         │
             │           │                                    │
             ▼           ▼                                    │
        ┌──────────┐ ┌──────────┐                            │
        │ INVOICE  │ │PROMOTION │                            │
        │(invoices)│ │(promotions)                           │
        ├──────────┤ ├──────────┤                            │
        │ id (PK)  │ │ id (PK)  │                            │
        │ invNumber│ │ code (UQ)│                            │
        │ issueDate│ │ description                           │
        │ totalAmt │ │ discount │                            │
        │ taxAmt   │ │ startDate│                            │
        │ pdfUrl   │ │ endDate  │                            │
        │ status   │ │ active   │                            │
        │ reserv_id│ │ maxUses  │                            │
        │ user_id  │ │ currUses │                            │
        │ payment_ │ └──────────┘                            │
        │   id (UQ)│                                         │
        └──────────┘                                         │
             │                                               │
             └───────────────────────────────────────────────┘


                    ┌─────────────────────┐
                    │   DESTINATION       │
                    │ (destinations)      │
                    ├─────────────────────┤
                    │ id (PK)             │
                    │ country             │
                    │ city                │
                    │ region              │
                    │ description         │
                    │ imageUrl            │
                    └──────────┬──────────┘
                               │
                         (1:N CASCADE)
                               │
                    ┌──────────▼──────────┐
                    │      OFFER          │
                    │    (offers)         │
                    ├─────────────────────┤
                    │ id (PK)             │
                    │ offer_type (DISC.)  │
                    │ title               │
                    │ description         │
                    │ basePrice           │
                    │ imageUrl            │
                    │ active              │
                    │ createdAt           │
                    │ updatedAt           │
                    │ destination_id (FK) │
                    └───┬────────┬────┬───┘
                        │        │    │
              (1:N)      │        │    │  (1:N)
              CASCADE    │        │    │  CASCADE
                        │        │    │
        ┌───────────────┘        │    └──────────────────┐
        │                        │                        │
        ▼                        ▼                        ▼
   ┌─────────────┐        ┌─────────────┐        ┌────────────┐
   │   FLIGHT    │        │    HOTEL    │        │  CIRCUIT   │
   │ (offers)    │        │   (offers)  │        │  (offers)  │
   ├─────────────┤        ├─────────────┤        ├────────────┤
   │ id (FK)     │        │ id (FK)     │        │ id (FK)    │
   │ airline     │        │ hotelName   │        │ duration   │
   │ flightNum   │        │ stars       │        │ difficulty │
   │ departure   │        │ address     │        │ offer_id   │
   │ arrival     │        │ amenities   │        │   (FK)     │
   │ depAirport  │        │ offer_id(FK)│        └────┬───────┘
   │ arrAirport  │        └─────────────┘             │
   │ flightClass │                            (1:N CASCADE)
   │ offer_id(FK)│                                    │
   └─────────────┘                            ┌───────▼────────┐
                                              │  CIRCUITSTEP   │
                                              │(circuit_steps) │
                                              ├────────────────┤
                                              │ id (PK)        │
                                              │ dayNumber      │
                                              │ location       │
                                              │ description    │
                                              │ accommodation  │
                                              │ circuit_id(FK) │
                                              └────────────────┘


                    ┌──────────────────────┐
                    │  AVAILABILITY        │
                    │ (availibilities)     │
                    ├──────────────────────┤
                    │ id (PK)              │
                    │ availableDate        │
                    │ spotsAvailable       │
                    │ spotsTotal           │
                    │ priceModifier        │
                    │ offer_id (FK)        │
                    │ UQ(offer,date)       │
                    └──────────────────────┘
                             ▲
                             │ (N:1)
                             │
                    ┌────────┴───────┐
                    │                │
                    │  (Lie OFFER et │
                    │  disponibilités)
                    │                │
                    └────────────────┘


                    ┌─────────────────────┐
                    │     REVIEW          │
                    │   (reviews)         │
                    ├─────────────────────┤
                    │ id (PK)             │
                    │ rating (1-5)        │
                    │ comment             │
                    │ createdAt           │
                    │ verified            │
                    │ user_id (FK)        │
                    │ offer_id (FK)       │
                    └─────────────────────┘
```

---

## 🔍 Résumé des Cardinalités

### ONE-TO-MANY (1:N)
- **User → Reservation** (1 utilisateur peut avoir N réservations)
- **User → Review** (1 utilisateur peut laisser N avis)
- **User → Notification** (1 utilisateur peut recevoir N notifications)
- **User → Payment** (1 utilisateur peut faire N paiements)
- **User → Invoice** (1 utilisateur peut avoir N factures)
- **Offer → Availability** (1 offre peut avoir N disponibilités)
- **Offer → Reservation** (1 offre peut avoir N réservations)
- **Offer → Review** (1 offre peut recevoir N avis)
- **Offer → Hotel/Flight/Circuit** (1 offre a N enfants de type spécifique)
- **Destination → Offer** (1 destination a N offres)
- **Circuit → CircuitStep** (1 circuit a N étapes)
- **Reservation → Notification** (1 réservation peut générer N notifications)

### ONE-TO-ONE (1:1)
- **Reservation ↔ Payment** (1 réservation a 1 paiement max)
- **Reservation ↔ Invoice** (1 réservation a 1 facture max)
- **Payment ↔ Invoice** (1 paiement génère 1 facture)

### MANY-TO-ONE (N:1)
- **Reservation → User** (N réservations appartiennent à 1 utilisateur)
- **Reservation → Offer** (N réservations concernent 1 offre)
- **Payment → Reservation** (N paiements sont liés à des réservations)
- **Payment → User** (N paiements appartiennent à 1 utilisateur)
- **Invoice → Reservation** (N factures sont liées à des réservations)
- **Invoice → User** (N factures appartiennent à 1 utilisateur)
- **Invoice → Payment** (N factures sont liées à des paiements)
- **Review → User** (N avis sont écrits par 1 utilisateur)
- **Review → Offer** (N avis concernent 1 offre)
- **Notification → User** (N notifications sont reçues par 1 utilisateur)
- **Notification → Reservation** (N notifications concernent des réservations)
- **CircuitStep → Circuit** (N étapes appartiennent à 1 circuit)
- **Offer → Destination** (N offres sont liées à 1 destination)
- **Flight → Offer** (N vols sont liés à 1 offre)
- **Hotel → Offer** (N hôtels sont liés à 1 offre)
- **Circuit → Offer** (N circuits sont liés à 1 offre)
- **Availability → Offer** (N disponibilités concernent 1 offre)

### MANY-TO-MANY (N:N)
- **User ↔ Role** (N utilisateurs peuvent avoir N rôles)
  - Table de liaison: `user_roles`
  - Colonnes: `user_id`, `role_id`

---

## 📝 Notes Importantes

1. **Inheritance Strategy SINGLE_TABLE** : Toutes les sous-classes (Flight, Hotel, Circuit) sont stockées dans la même table `offers` avec une colonne discriminante `offer_type`.

2. **Cascade Operations** : Les suppressions en cascade signifient que supprimer un parent supprime ses enfants (ex: supprimer une réservation supprime ses notifications).

3. **OrphanRemoval** : Si on retire un enfant de la collection parent, l'enfant est automatiquement supprimé de la base de données.

4. **Lazy Loading** : Les relations avec `LAZY` ne sont chargées que quand on y accède (optimisation).

5. **EAGER Loading** : Les rôles utilisateur sont chargés immédiatement pour optimiser les vérifications de permissions.

6. **Unique Constraints** : Plusieurs champs ont des contraintes UNIQUE (email, code promo, numéro de confirmation, etc.).

7. **Temporal Types** : 
   - `DATE` : Stocke uniquement la date
   - `TIMESTAMP` : Stocke date + heure

8. **Precision et Scale** : Pour les montants financiers, on utilise `precision=10, scale=2` pour éviter les erreurs d'arrondi (format: 99999999.99)

9. **LOB (Large Object)** : Utilisé pour stocker du texte long (descriptions, messages, etc.)

10. **Énums** : Utilisés pour les statuts, types, etc. (stockés en STRING pour plus de flexibilité)
