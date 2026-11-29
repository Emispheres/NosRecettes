# NosRecettes (Les Meilleures Recettes)

Site communautaire de recettes de cuisine avec système de vote et de modération.
Projet de formation (Concepteur Développeur d'Applications, LDNR, 2026) réalisé **en équipe** avec Git et GitLab.

## Fonctionnalités

- Inscription, connexion et déconnexion (utilisateur / administrateur)
- Dépôt de recettes : titre, ingrédients, difficulté de 1 à 5, description
- Votes positifs / négatifs (un vote par utilisateur et par recette, pendant 30 jours), score en pourcentage
- Commentaires, signalement par les visiteurs, validation ou suppression par l'administrateur
- Accueil : top 3 des 30 derniers jours et 10 recettes les plus récentes
- Profil : recettes de l'utilisateur et scores, changement de mot de passe, désinscription
- Administration : recettes, commentaires signalés, comptes (désactivation, réactivation, suppression)

## Stack

Java 17, Jakarta EE (servlets, JSP/JSTL), Hibernate Validator, MariaDB (JDBC), Maven, Tomcat 10+.

Architecture en couches : `entites`, `dao` (DAOFactory), `servlets`, `forms` (validation), `filtres` (connexion, UTF-8).
Les mots de passe sont hachés (PBKDF2).
Le modèle de données (MCD) et la maquette sont dans le dossier `ressources/`.

## Lancer le projet

1. Prérequis : JDK 17, Maven, un serveur Tomcat 10+ et une base MariaDB.
2. Copier `src/main/resources/db.properties.example` en `db.properties` et renseigner les identifiants de votre base.
3. Créer les tables selon le MCD (`ressources/MCD-Recettes.jpg`).
4. `mvn package`, puis déployer `target/NosRecettes-1.0-SNAPSHOT.war` sur Tomcat.

## Remarques

- La base de données utilisée pendant la formation n'est plus accessible. Les identifiants ont été retirés du dépôt, y compris de l'historique : les valeurs `votre_identifiant` / `votre_mot_de_passe` / `ma_base` qui apparaissent dans les anciens commits sont des valeurs d'exemple, pas un oubli.
- Compte administrateur de **test** attendu en base : `admin@admin.fr` / `admin` (projet pédagogique, ne pas réutiliser en production).
