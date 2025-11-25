# NOSCinema (CineFX)

Application JavaFX de gestion de cinéma :
- Gestion des films, salles, tarifs, séances, réservations
- Rapports de recettes calculés à partir d'une base MySQL via Hibernate

## Prérequis

- Java JDK 21 (recommandé, cohérent avec le `pom.xml`)
- Maven 3.x
- MySQL (ou MariaDB) avec une base nommée `cinefx` (par défaut)

## Configuration de la base de données

Édite `src/main/resources/hibernate.cfg.xml` :

```xml
<property name="connection.url">jdbc:mysql://localhost:3306/cinefx?useSSL=false&amp;serverTimezone=UTC</property>
<property name="connection.username">root</property>
<property name="connection.password">votre_mot_de_passe</property>
```

> Tu peux garder un `hibernate.cfg.example.xml` dans le dépôt et mettre le vrai fichier dans le `.gitignore`.

## Lancer l'application JavaFX

À la racine du projet :

```bash
mvn clean javafx:run
```

L'application principale est `com.cinefx.CineFXApp`.

## Structure du projet

- `src/main/java/com/cinefx/CineFXApp.java`  
  Application JavaFX et scènes (accueil, films, salles, tarifs, séances, réservations, recettes).
- `src/main/java/com/cinefx/Main.java`  
  Programme console de test des services.
- `src/main/java/com/cinefx/models`  
  Entités JPA (`Film`, `Salle`, `Tarif`, `Seance`, `Reservation`).
- `src/main/java/com/cinefx/dao`  
  DAO Hibernate (accès MySQL).
- `src/main/java/com/cinefx/services`  
  Logique métier (gestion des films, salles, tarifs, séances, réservations, recettes).
- `src/main/java/com/cinefx/controllers`  
  Contrôleurs JavaFX pour les vues FXML.
- `src/main/resources/com/cinefx/views`  
  Fichiers FXML.

## Notes sur la persistance

- Les listes affichées dans l'UI (`ListView`) sont alimentées par les DAO :
  - Films : `filmDAO.lireTous()`
  - Salles : `salleDAO.lireTous()`
  - Tarifs : `tarifDAO.lireTous()`
  - Séances : `seanceDAO.lireTous()`
  - Réservations : `reservationDAO.lireTous()`
- Les rapports de recettes utilisent aussi `ReservationDAO` et `SeanceDAO` pour être synchronisés avec la base.

## Compilation

Le projet utilise Java 21 via l’option Maven :

```xml
<maven.compiler.release>21</maven.compiler.release>
```

Assure-toi que ton IDE pointe bien sur un JDK 21.
