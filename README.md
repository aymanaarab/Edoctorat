# eDoctorat - Système de Gestion des Études Doctorales

## 📋 Description du Projet

**eDoctorat** est une plateforme complète de gestion des études doctorales et programmes de recherche au sein des institutions académiques. Il s'agit d'une application backend robuste et sécurisée, conçue pour faciliter la gestion intégrée des candidatures, inscriptions, sujets de recherche et commissions évaluatrices pour les programmes doctoraux.

Ce système offre une solution centralisée permettant aux institutions académiques de gérer efficacement l'admission des candidats doctoraux, le suivi des recherches, la gestion des superviseurs académiques et l'administration des examens et commissions.

## ✨ Fonctionnalités Principales

### 👥 Gestion des Utilisateurs et Authentification
- Authentification multi-rôles (Candidats, Professeurs, Directeurs de Pôle)
- Système de connexion sécurisé avec tokens JWT
- Authentification OAuth2 avec Google
- Gestion des sessions et permissions utilisateur
- Inscription et vérification d'email

### 🎓 Gestion des Candidatures
- Inscription de nouveaux candidats doctoraux
- Gestion des profils de candidats
- Suivi des candidatures aux sujets de recherche
- Notifications automatiques aux candidats
- Historique des applications et décisions

### 📚 Administration des Sujets de Recherche
- Publication et gestion des sujets de recherche doctoraux
- Association des sujets aux professeurs superviseurs
- Gestion des structures de recherche (laboratoires, CED)
- Filtrage et consultation des sujets disponibles

### 👨‍🏫 Gestion Académique
- Gestion des professeurs et superviseurs de recherche
- Administration des formations doctorales
- Gestion des établissements d'enseignement
- Gestion des laboratoires de recherche

### 📋 Gestion des Commissions et Examens
- Création et administration des commissions d'évaluation
- Gestion des examinateurs
- Suivi des inscriptions académiques
- Gestion des examens et évaluations

### ⚙️ Configuration et Administration
- Paramètres système configurables
- Gestion centralisée des configurations
- Logs d'activité et suivi

## 🏗️ Architecture Technique

### Stack Technologique

**Framework Backend:**
- **Spring Boot 3.1.5** - Framework d'application Java moderne
- **Spring Security** - Authentification et autorisation
- **Spring Data JPA** - Accès aux données avec ORM
- **Spring Session JDBC** - Gestion des sessions

**Base de Données:**
- **MySQL 8.0.28** - Système de gestion de base de données relationnel
- **Hibernate** - Framework de mapping objet-relationnel

**Sécurité:**
- **JWT (JJWT 0.11.5)** - Tokens Web JSON pour l'authentification
- **BCrypt** - Hachage sécurisé des mots de passe
- **Google OAuth2** - Authentification tierce

**Services Additionnels:**
- **Mailtrap SMTP** - Service d'envoi d'emails
- **Apache Commons FileUpload** - Gestion des téléchargements de fichiers

**Outils de Productivité:**
- **Lombok 1.18.36** - Réduction du code boilerplate
- **Maven** - Gestion des dépendances et build

### Configuration Technique

- **Langage Java:** Version 21
- **Base de Données:** MySQL - `jdbc:mysql://localhost:3308/edoctest`
- **Port d'Application:** 8080 (par défaut)
- **CORS:** Configuré pour `http://localhost:4200` (frontend Angular)
- **Délai d'Expiration JWT:** 24 heures
- **Gestion des Sessions:** IF_REQUIRED avec stockage JDBC

## 🗂️ Structure du Projet

```
edoctorat_/
│
├─ src/main/java/com/rh/edoctorat_backend/
│  ├─ config/                 # Classes de configuration (Sécurité, BD, etc.)
│  ├─ controllers/            # Contrôleurs REST API (12)
│  ├─ services/               # Logique métier (7 services)
│  ├─ repositories/           # Accès aux données (8 repositories)
│  ├─ models/                 # Entités JPA (22 modèles)
│  ├─ dtos/                   # Objets de transfert de données (13)
│  ├─ mappers/                # Mappers DTO
│  ├─ exceptions/             # Exceptions personnalisées
│  ├─ utils/                  # Classes utilitaires
│  └─ EdoctoratBackendApplication.java
│
├─ src/main/resources/
│  ├─ application.properties   # Configuration principale
│  └─ application copy.properties
│
├─ src/test/                  # Tests unitaires
├─ uploads/                   # Répertoire des téléchargements
├─ .mvn/                      # Maven wrapper
├─ pom.xml                    # Configuration Maven
└─ README.md                  # Cette documentation

```

## 🚀 Installation et Mise en Place

### Prérequis

- **Java 21** ou version supérieure
- **Maven 3.6+**
- **MySQL 8.0+** sur le port 3308
- **Git**

### Étapes d'Installation

1. **Cloner le repository:**
```bash
git clone <repository-url>
cd edoctorat_
```

2. **Configurer la base de données:**
   - Créer une base de données MySQL nommée `edoctest`
   - Installer MySQL en écoute sur le port 3308
   - Les tables seront créées automatiquement par Hibernate

3. **Configurer les propriétés d'application:**
   - Modifier `src/main/resources/application.properties`
   - Adapter les paramètres de connexion à la base de données
   - Configurer les credentials Google OAuth2 si nécessaire
   - Configurer les paramètres Mailtrap SMTP pour l'envoi d'emails

4. **Compiler et construire le projet:**
```bash
mvn clean install
```

5. **Lancer l'application:**
```bash
mvn spring-boot:run
```

L'application sera accessible sur `http://localhost:8080`

## ⚙️ Configuration

### Application.properties - Configurations Clés

**Base de Données:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3308/edoctest
spring.datasource.username=root
spring.datasource.password=123456
```

**JWT:**
```properties
app.jwt.secret=sd65sd65sd56ds56sd566sd5sd65s5d665sd5eznhjhjs
app.jwt.expiration=86400000
```

**CORS et Frontend:**
```properties
spring.web.cors.allowed-origins=http://localhost:4200
```

**Email (Mailtrap):**
- Configuration SMTP pour l'envoi de notifications et vérifications d'email

**Google OAuth2:**
- Client ID et Secret configurables dans les propriétés

## 📡 Points d'Accès API

L'application expose les endpoints REST suivants (consultez `apis.txt` pour la liste complète):

### Authentification
- `POST /api/auth/login` - Connexion utilisateur
- `POST /api/auth/refresh-token` - Renouvellement du token JWT
- `POST /api/auth/verify-email` - Vérification d'email

### Candidats
- `GET/POST/PUT/DELETE /api/candidats` - Gestion des profils candidats
- `GET /api/candidats/{id}` - Consultation du profil

### Professeurs
- `GET /api/professeurs` - Liste des professeurs
- `GET /api/professeurs/{id}` - Détails du professeur

### Sujets de Recherche
- `GET /api/sujets` - Consultation des sujets disponibles
- `POST /api/sujets` - Publication d'un nouveau sujet (Professeur)
- `GET/PUT/DELETE /api/sujets/{id}` - Gestion d'un sujet

### Candidatures
- `POST /api/postuler` - Soumettre une candidature
- `GET /api/postuler` - Historique des candidatures
- `GET /api/postuler/{id}` - Détails d'une candidature

### Commissions et Examens
- `GET/POST /api/commission` - Gestion des commissions
- `GET/POST /api/examiner` - Gestion des examinateurs

### Inscriptions
- `GET /api/inscription` - Gestion des inscriptions académiques

## 👥 Rôles et Permissions

L'application supporte trois rôles principaux:

1. **Candidat (CANDIDAT_ROLE)**
   - Consulter les sujets disponibles
   - Soumettre une candidature
   - Gérer son profil
   - Recevoir les notifications

2. **Professeur (PROFESSOR_ROLE)**
   - Publier des sujets de recherche
   - Superviser les candidats
   - Participer aux commissions d'évaluation

3. **Directeur de Pôle (DIRECTEUR_POLE_ROLE)**
   - Gérer les sujets du pôle
   - Consulter toutes les inscriptions
   - Administrer les formations doctorales

## 📊 Modèle de Données

Le projet inclut 22 entités principales:
- **Candidat** - Profils des candidats doctoraux
- **User** - Comptes utilisateurs avec authentification
- **Professeur** - Superviseurs académiques
- **Sujet** - Sujets de recherche
- **FormationDoctorale** - Programmes doctoraux
- **CED** - Écoles doctorales collectives
- **Etablissement** - Institutions académiques
- **Laboratoire** - Laboratoires de recherche
- **Postuler** - Candidatures aux sujets
- **Inscription** - Inscriptions académiques
- **Commission** - Commissions d'évaluation
- **Examiner** - Examinateurs
- **Notification** - Notifications système
- Et autres entités de support...

## 🔒 Sécurité

L'application implémente plusieurs niveaux de sécurité:

- **Authentification JWT** - Tokens Bearer pour l'accès aux ressources
- **Chiffrage de mots de passe** - BCrypt pour le stockage sécurisé
- **CORS** - Restriction des domaines d'accès
- **Contrôle d'accès basé sur les rôles (RBAC)** - Permissions par rôle utilisateur
- **Validation d'email** - Vérification avant activation du compte
- **Sessions gérées** - Stockage sécurisé en base de données

## 📧 Notifications et Communication

- **Vérification d'email** - Tokens de confirmation automatiques
- **Notifications système** - Alertes pour les candidats
- **Service SMTP** - Envoi d'emails via Mailtrap

## 🛠️ Développement

### Lancer les tests
```bash
mvn test
```

### Construire le JAR
```bash
mvn clean package
```

### Générer la documentation
```bash
mvn javadoc:javadoc
```

## 📝 Conventions de Code

- **Langage:** Java 21 (avec preview features)
- **Build Tool:** Maven
- **Logging:** SLF4J (via Spring Boot)
- **Format Code:** Conventions de nommage Spring Boot standard

## 🤝 Contribution

Les contributions au projet sont bienvenues. Pour contribuer:

1. Créer une branche de feature (`feature/nom-feature`)
2. Commiter les modifications
3. Pousser vers la branche
4. Ouvrir une Pull Request avec description détaillée

## 📜 Licence et Droits d'Auteur

Ce projet est développé pour l'institution académique. Tous les droits sont réservés.

**Développeurs:** Aymane, Aymane , Chaymae, Ghita

## 📞 Support et Contact

Pour toute question ou problème:
- Consulter la documentation technique (`apis.txt`)
- Vérifier les logs d'application
- Contacter l'équipe de développement

## 🔗 Ressources Connexes

- **Frontend:** Application Angular sur `http://localhost:4200`
- **Base de Données:** MySQL sur `localhost:3308`
- **Documentation API:** `apis.txt`

---

**Version:** 1.0.0
**Dernier Mise à Jour:** Février 2025
**État:** Production
