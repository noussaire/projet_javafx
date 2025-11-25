package com.cinefx;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.cinefx.dao.FilmDAO;
import com.cinefx.dao.ReservationDAO;
import com.cinefx.dao.SalleDAO;
import com.cinefx.dao.SeanceDAO;
import com.cinefx.dao.TarifDAO;
import com.cinefx.models.Film;
import com.cinefx.models.Reservation;
import com.cinefx.models.Salle;
import com.cinefx.models.Seance;
import com.cinefx.models.Tarif;
import com.cinefx.services.GestionFilms;
import com.cinefx.services.GestionRecettes;
import com.cinefx.services.GestionReservations;
import com.cinefx.services.GestionSalles;
import com.cinefx.services.GestionSeances;
import com.cinefx.services.GestionTarifs;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Application principale JavaFX complète
 */
public class CineFXApp extends Application {
    
    // Services / DAO partagés
    public static GestionFilms gestionFilms;
    public static FilmDAO filmDAO;
    public static GestionSalles gestionSalles;
    public static SalleDAO salleDAO;
    public static GestionTarifs gestionTarifs;
    public static TarifDAO tarifDAO;
    public static GestionSeances gestionSeances;
    public static SeanceDAO seanceDAO;
    public static GestionReservations gestionReservations;
    public static ReservationDAO reservationDAO;
    public static GestionRecettes gestionRecettes;
    
    @Override
    public void start(Stage primaryStage) {
        initialiserServices();
        
        primaryStage.setTitle("CineFX - Gestion de Cinéma");
        primaryStage.setScene(creerSceneAccueil(primaryStage));
        primaryStage.setWidth(1000);
        primaryStage.setHeight(700);
        primaryStage.show();
    }
    
    /**
     * Initialiser les services avec données de test
     */
    private void initialiserServices() {
        gestionFilms = new GestionFilms();
        filmDAO = new FilmDAO();
        gestionSalles = new GestionSalles();
        salleDAO = new SalleDAO();
        gestionTarifs = new GestionTarifs();
        tarifDAO = new TarifDAO();
        gestionSeances = new GestionSeances();
        seanceDAO = new SeanceDAO();
        gestionReservations = new GestionReservations();
        reservationDAO = new ReservationDAO();
        gestionRecettes = new GestionRecettes(gestionReservations, reservationDAO);
        
        System.out.println("🔄 Initialisation des données de test...");
        
        // Films
        gestionFilms.ajouterFilm("Avatar 2", "Science-Fiction", 192);
        gestionFilms.ajouterFilm("Le Parrain", "Drame", 175);
        gestionFilms.ajouterFilm("Inception", "Science-Fiction", 148);
        
        // Salles
        gestionSalles.ajouterSalle("Salle 1", 100);
        gestionSalles.ajouterSalle("Salle IMAX", 150);
        gestionSalles.ajouterSalle("Salle 3D", 80);
        
        // Tarifs
        gestionTarifs.ajouterTarif("Plein tarif", 10.50);
        gestionTarifs.ajouterTarif("Étudiant", 7.50);
        gestionTarifs.ajouterTarif("Enfant", 5.00);
        
        System.out.println("✅ Données chargées\n");
    }
    
    /**
     * Scène d'accueil
     */
    private Scene creerSceneAccueil(Stage stage) {
        Label titre = new Label("🎬 NOSCinema");
        titre.setStyle("-fx-font-size: 42px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        Label sousTitre = new Label("Système de Gestion de Cinéma");
        sousTitre.setStyle("-fx-font-size: 18px; -fx-text-fill: #7f8c8d;");
        
        // Boutons du menu principal
        Button btnFilms = creerBoutonMenu("📽️ Gestion des Films", "#3498db");
        btnFilms.setOnAction(e -> stage.setScene(creerSceneFilms(stage)));
        
        Button btnSalles = creerBoutonMenu("🏢 Gestion des Salles", "#9b59b6");
        btnSalles.setOnAction(e -> stage.setScene(creerSceneSalles(stage)));
        
        Button btnTarifs = creerBoutonMenu("💳 Gestion des Tarifs", "#1abc9c");
        btnTarifs.setOnAction(e -> stage.setScene(creerSceneTarifs(stage)));
        
        Button btnSeances = creerBoutonMenu("🎬 Gestion des Séances", "#e67e22");
        btnSeances.setOnAction(e -> stage.setScene(creerSceneSeances(stage)));
        
        Button btnReservations = creerBoutonMenu("🎫 Gestion des Réservations", "#e74c3c");
        btnReservations.setOnAction(e -> stage.setScene(creerSceneReservations(stage)));
        
        Button btnRecettes = creerBoutonMenu("💰 Rapport des Recettes", "#27ae60");
        btnRecettes.setOnAction(e -> stage.setScene(creerSceneRecettes(stage)));
        
        Button btnQuitter = creerBoutonMenu("❌ Quitter", "#95a5a6");
        btnQuitter.setOnAction(e -> stage.close());
        
        // Layout en grille
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);
        
        grid.add(btnFilms, 0, 0);
        grid.add(btnSalles, 1, 0);
        grid.add(btnTarifs, 0, 1);
        grid.add(btnSeances, 1, 1);
        grid.add(btnReservations, 0, 2);
        grid.add(btnRecettes, 1, 2);
        
        VBox layout = new VBox(30);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.getChildren().addAll(titre, sousTitre, grid, btnQuitter);
        layout.setStyle("-fx-background-color: #ecf0f1;");
        
        return new Scene(layout, 1000, 700);
    }
    
    /**
     * Créer un bouton stylisé
     */
    private Button creerBoutonMenu(String texte, String couleur) {
        Button btn = new Button(texte);
        btn.setPrefWidth(350);
        btn.setPrefHeight(60);
        btn.setStyle(
            "-fx-font-size: 16px; " +
            "-fx-background-color: " + couleur + "; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 10; " +
            "-fx-cursor: hand;"
        );
        
        // Effet hover
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-font-size: 17px; " +
            "-fx-background-color: " + couleur + "; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 10; " +
            "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-font-size: 16px; " +
            "-fx-background-color: " + couleur + "; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 10; " +
            "-fx-cursor: hand;"
        ));
        
        return btn;
    }
    
    /**
     * ÉCRAN FILMS
     */
    private Scene creerSceneFilms(Stage stage) {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #ecf0f1;");
        
        // Titre
        Label titre = new Label("📽️ Gestion des Films");
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        
        // Bouton retour (placé dans le header pour être toujours visible)
        Button btnRetour = new Button("⬅️ Retour au Menu");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        btnRetour.setOnAction(e -> stage.setScene(creerSceneAccueil(stage)));

        HBox header = new HBox();
        header.setSpacing(10);
        header.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().addAll(titre, spacer, btnRetour);
        
        // Liste des films (chargés depuis la base via Hibernate)
        ListView<String> listView = new ListView<>();
        listView.setPrefHeight(300); // ✅ Limite la hauteur
        actualiserListeFilms(listView);
        
        // Formulaire d'ajout
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));
        form.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        TextField txtTitre = new TextField();
        txtTitre.setPromptText("Titre du film");
        txtTitre.setPrefWidth(250);
        
        ComboBox<String> comboGenre = new ComboBox<>(FXCollections.observableArrayList(
            "Action", "Comédie", "Drame", "Science-Fiction", "Horreur", "Animation", "Thriller"
        ));
        comboGenre.setPromptText("Sélectionner un genre");
        comboGenre.setPrefWidth(250);
        
        TextField txtDuree = new TextField();
        txtDuree.setPromptText("Durée (minutes)");
        txtDuree.setPrefWidth(250);
        
        Button btnAjouter = new Button("➕ Ajouter le Film");
        btnAjouter.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");
        btnAjouter.setOnAction(e -> {
            try {
                String titre2 = txtTitre.getText().trim();
                String genre = comboGenre.getValue();
                int duree = Integer.parseInt(txtDuree.getText().trim());
                
                if (titre2.isEmpty() || genre == null) {
                    afficherErreur("Erreur", "Veuillez remplir tous les champs");
                    return;
                }
                
                Film film = new Film(titre2, genre, duree);
                filmDAO.creer(film);
                actualiserListeFilms(listView);
                
                txtTitre.clear();
                comboGenre.setValue(null);
                txtDuree.clear();
                
                afficherMessage("Succès", "Film ajouté avec succès !");
            } catch (NumberFormatException ex) {
                afficherErreur("Erreur", "La durée doit être un nombre");
            }
        });
        
        form.add(new Label("Titre :"), 0, 0);
        form.add(txtTitre, 1, 0);
        form.add(new Label("Genre :"), 0, 1);
        form.add(comboGenre, 1, 1);
        form.add(new Label("Durée :"), 0, 2);
        form.add(txtDuree, 1, 2);
        form.add(btnAjouter, 1, 3);
        
        VBox topBox = new VBox(10, header, listView);
        VBox bottomBox = new VBox(15, form);
        
        layout.setTop(topBox);
        layout.setBottom(bottomBox);
        
        return new Scene(layout, 1000, 700);
    }
    
    private void actualiserListeFilms(ListView<String> listView) {
        listView.getItems().clear();
        for (var film : filmDAO.lireTous()) {
            listView.getItems().add(
                String.format("[ID:%d] %s - %s (%d min)",
                    film.getId(), film.getTitre(), film.getGenre(), film.getDuree())
            );
        }
    }
    
    /**
     * ÉCRAN SALLES
     */
    private Scene creerSceneSalles(Stage stage) {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #ecf0f1;");
        
        Label titre = new Label("🏢 Gestion des Salles");
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        
        // Bouton retour aligné comme sur l'écran Films
        Button btnRetour = new Button("⬅️ Retour au Menu");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        btnRetour.setOnAction(e -> stage.setScene(creerSceneAccueil(stage)));

        HBox header = new HBox();
        header.setSpacing(10);
        header.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().addAll(titre, spacer, btnRetour);

        ListView<String> listView = new ListView<>();
        listView.setPrefHeight(300); // ✅ Limite la hauteur
        actualiserListeSalles(listView);

        // Formulaire
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));
        form.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom de la salle");

        TextField txtCapacite = new TextField();
        txtCapacite.setPromptText("Capacité");

        Button btnAjouter = new Button("➕ Ajouter la Salle");
        btnAjouter.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white;");
        btnAjouter.setOnAction(e -> {
            try {
                String nom = txtNom.getText().trim();
                int capacite = Integer.parseInt(txtCapacite.getText().trim());

                if (nom.isEmpty()) {
                    afficherErreur("Erreur", "Le nom ne peut pas être vide");
                    return;
                }

                Salle salle = new Salle(nom, capacite);
                salleDAO.creer(salle);
                actualiserListeSalles(listView);

                txtNom.clear();
                txtCapacite.clear();

                afficherMessage("Succès", "Salle ajoutée avec succès !");
            } catch (NumberFormatException ex) {
                afficherErreur("Erreur", "La capacité doit être un nombre");
            }
        });

        form.add(new Label("Nom :"), 0, 0);
        form.add(txtNom, 1, 0);
        form.add(new Label("Capacité :"), 0, 1);
        form.add(txtCapacite, 1, 1);
        form.add(btnAjouter, 1, 2);

        VBox topBox = new VBox(10, header, listView);
        VBox bottomBox = new VBox(15, form);

        layout.setTop(topBox);
        layout.setBottom(bottomBox);

        return new Scene(layout, 1000, 700);
    }

    private void actualiserListeSalles(ListView<String> listView) {
        listView.getItems().clear();
        for (var salle : salleDAO.lireTous()) {
            listView.getItems().add(
                String.format("[ID:%d] %s - Capacité: %d places",
                    salle.getId(), salle.getNom(), salle.getCapacite())
            );
        }
    }

    /**
     * ÉCRAN TARIFS
     */
    private Scene creerSceneTarifs(Stage stage) {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #ecf0f1;");
        
        Label titre = new Label("💳 Gestion des Tarifs");
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        
        // Bouton retour aligné comme sur les autres écrans
        Button btnRetour = new Button("⬅️ Retour au Menu");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        btnRetour.setOnAction(e -> stage.setScene(creerSceneAccueil(stage)));

        HBox header = new HBox();
        header.setSpacing(10);
        header.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().addAll(titre, spacer, btnRetour);
        
        ListView<String> listView = new ListView<>();
        listView.setPrefHeight(300); // ✅ Limite la hauteur
        actualiserListeTarifs(listView);
        
        // Formulaire
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));
        form.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        TextField txtLibelle = new TextField();
        txtLibelle.setPromptText("Libellé (ex: Plein tarif)");
        
        TextField txtPrix = new TextField();
        txtPrix.setPromptText("Prix (ex: 10.50)");
        
        Button btnAjouter = new Button("➕ Ajouter le Tarif");
        btnAjouter.setStyle("-fx-background-color: #1abc9c; -fx-text-fill: white;");
        btnAjouter.setOnAction(e -> {
            try {
                String libelle = txtLibelle.getText().trim();
                double prix = Double.parseDouble(txtPrix.getText().trim());
                
                if (libelle.isEmpty()) {
                    afficherErreur("Erreur", "Le libellé ne peut pas être vide");
                    return;
                }
                
                Tarif tarif = new Tarif(libelle, prix);
                tarifDAO.creer(tarif);
                actualiserListeTarifs(listView);
                
                txtLibelle.clear();
                txtPrix.clear();
                
                afficherMessage("Succès", "Tarif ajouté avec succès !");
            } catch (NumberFormatException ex) {
                afficherErreur("Erreur", "Le prix doit être un nombre (ex: 10.50)");
            }
        });
        
        form.add(new Label("Libellé :"), 0, 0);
        form.add(txtLibelle, 1, 0);
        form.add(new Label("Prix (€) :"), 0, 1);
        form.add(txtPrix, 1, 1);
        form.add(btnAjouter, 1, 2);
        
        VBox topBox = new VBox(10, header, listView);
        VBox bottomBox = new VBox(15, form);
        
        layout.setTop(topBox);
        layout.setBottom(bottomBox);
        
        return new Scene(layout, 1000, 700);
    }
    
    private void actualiserListeTarifs(ListView<String> listView) {
        listView.getItems().clear();
        for (var tarif : tarifDAO.lireTous()) {
            listView.getItems().add(
                String.format("[ID:%d] %s - %.2f€", 
                    tarif.getId(), tarif.getLibelle(), tarif.getPrix())
            );
        }
    }
    
    /**
     * ÉCRAN SÉANCES - ✅ VERSION CORRIGÉE
     */
    private Scene creerSceneSeances(Stage stage) {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #ecf0f1;");
        
        Label titre = new Label("🎬 Gestion des Séances");
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        
        Button btnRetour = new Button("⬅️ Retour au Menu");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        btnRetour.setOnAction(e -> stage.setScene(creerSceneAccueil(stage)));

        HBox header = new HBox();
        header.setSpacing(10);
        header.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().addAll(titre, spacer, btnRetour);
        
        // ✅ ListView avec hauteur limitée
        ListView<String> listView = new ListView<>();
        listView.setPrefHeight(250);  // ✅ MODIFICATION: Limite la hauteur
        actualiserListeSeances(listView);
        
        // Formulaire de programmation
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));
        form.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        // ComboBox pour film (chargés depuis la base)
        ComboBox<String> comboFilm = new ComboBox<>();
        for (var film : filmDAO.lireTous()) {
            comboFilm.getItems().add("[" + film.getId() + "] " + film.getTitre());
        }
        comboFilm.setPromptText("Sélectionner un film");
        
        // ComboBox pour salle (chargées depuis la base)
        ComboBox<String> comboSalle = new ComboBox<>();
        for (var salle : salleDAO.lireTous()) {
            comboSalle.getItems().add("[" + salle.getId() + "] " + salle.getNom());
        }
        comboSalle.setPromptText("Sélectionner une salle");
        
        // ComboBox pour tarif (chargés depuis la base)
        ComboBox<String> comboTarif = new ComboBox<>();
        for (var tarif : tarifDAO.lireTous()) {
            comboTarif.getItems().add("[" + tarif.getId() + "] " + tarif.getLibelle());
        }
        comboTarif.setPromptText("Sélectionner un tarif");
        
        // Date et heure
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Date de la séance");
        
        ComboBox<String> comboHeure = new ComboBox<>(FXCollections.observableArrayList(
            "14:00", "16:00", "18:00", "20:00", "22:00"
        ));
        comboHeure.setPromptText("Heure");
        
        Button btnProgrammer = new Button("➕ Programmer la Séance");
        btnProgrammer.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white;");
        btnProgrammer.setOnAction(e -> {
            try {
                if (comboFilm.getValue() == null || comboSalle.getValue() == null || 
                    comboTarif.getValue() == null || datePicker.getValue() == null || 
                    comboHeure.getValue() == null) {
                    afficherErreur("Erreur", "Veuillez remplir tous les champs");
                    return;
                }
                
                // Extraire les IDs
                int filmId = Integer.parseInt(comboFilm.getValue().split("]")[0].substring(1));
                int salleId = Integer.parseInt(comboSalle.getValue().split("]")[0].substring(1));
                int tarifId = Integer.parseInt(comboTarif.getValue().split("]")[0].substring(1));
                
                Film film = filmDAO.lire(filmId);
                Salle salle = salleDAO.lire(salleId);
                Tarif tarif = tarifDAO.lire(tarifId);
                
                LocalDate date = datePicker.getValue();
                LocalTime heure = LocalTime.parse(comboHeure.getValue());
                LocalDateTime dateHeure = LocalDateTime.of(date, heure);
                
                Seance seance = gestionSeances.programmerSeance(film, salle, dateHeure, tarif);
                
                if (seance != null) {
                    seanceDAO.creer(seance);
                    actualiserListeSeances(listView);
                    afficherMessage("Succès", "Séance programmée avec succès !");
                    
                    comboFilm.setValue(null);
                    comboSalle.setValue(null);
                    comboTarif.setValue(null);
                    datePicker.setValue(null);
                    comboHeure.setValue(null);
                }
            } catch (Exception ex) {
                afficherErreur("Erreur", "Erreur lors de la programmation : " + ex.getMessage());
            }
        });
        
        form.add(new Label("Film :"), 0, 0);
        form.add(comboFilm, 1, 0);
        form.add(new Label("Salle :"), 0, 1);
        form.add(comboSalle, 1, 1);
        form.add(new Label("Tarif :"), 0, 2);
        form.add(comboTarif, 1, 2);
        form.add(new Label("Date :"), 0, 3);
        form.add(datePicker, 1, 3);
        form.add(new Label("Heure :"), 0, 4);
        form.add(comboHeure, 1, 4);
        form.add(btnProgrammer, 1, 5);
        
        VBox topBox = new VBox(10, header, listView);
        
        // ✅ MODIFICATION: ScrollPane pour rendre le formulaire scrollable
        ScrollPane scrollPane = new ScrollPane(form);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(300);
        scrollPane.setStyle("-fx-background: white; -fx-background-color: transparent;");
        
        VBox bottomBox = new VBox(15, scrollPane);
        
        layout.setTop(topBox);
        layout.setBottom(bottomBox);
        
        return new Scene(layout, 1000, 700);
    }
    
    private void actualiserListeSeances(ListView<String> listView) {
        listView.getItems().clear();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        // On lit directement toutes les séances depuis la base via le DAO
        for (var seance : seanceDAO.lireTous()) {
            listView.getItems().add(
                String.format("[ID:%d] %s | %s | %s | %d/%d places",
                    seance.getId(),
                    seance.getFilm().getTitre(),
                    seance.getSalle().getNom(),
                    seance.getDateHeure().format(formatter),
                    seance.getNbPlacesReservees(),
                    seance.getSalle().getCapacite())
            );
        }
        if (listView.getItems().isEmpty()) {
            listView.getItems().add("Aucune séance programmée");
        }
    }
    
    /**
     * ÉCRAN RÉSERVATIONS
     */
    private Scene creerSceneReservations(Stage stage) {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #ecf0f1;");
        
        Label titre = new Label("🎫 Gestion des Réservations");
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        
        Button btnRetour = new Button("⬅️ Retour au Menu");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        btnRetour.setOnAction(e -> stage.setScene(creerSceneAccueil(stage)));

        HBox header = new HBox();
        header.setSpacing(10);
        header.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().addAll(titre, spacer, btnRetour);
        
        ListView<String> listView = new ListView<>();
        listView.setPrefHeight(250); // ✅ Limite la hauteur
        actualiserListeReservations(listView);
        
        // Formulaire de réservation
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));
        form.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        ComboBox<String> comboSeance = new ComboBox<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        for (var seance : seanceDAO.lireTous()) {
            comboSeance.getItems().add(
                "[" + seance.getId() + "] " + seance.getFilm().getTitre() + 
                " - " + seance.getDateHeure().format(formatter)
            );
        }
        comboSeance.setPromptText("Sélectionner une séance");
        
        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom du client");
        
        TextField txtNbPlaces = new TextField();
        txtNbPlaces.setPromptText("Nombre de places");
        
        Button btnReserver = new Button("➕ Créer la Réservation");
        btnReserver.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        btnReserver.setOnAction(e -> {
            try {
                if (comboSeance.getValue() == null || txtNom.getText().trim().isEmpty()) {
                    afficherErreur("Erreur", "Veuillez remplir tous les champs");
                    return;
                }
                
                int seanceId = Integer.parseInt(comboSeance.getValue().split("\\]")[0].substring(1));
                String nom = txtNom.getText().trim();
                int nbPlaces = Integer.parseInt(txtNbPlaces.getText().trim());
                
                Seance seance = seanceDAO.lire(seanceId);
                
                Reservation reservation = gestionReservations.creerReservation(seance, nom, nbPlaces);
                
                if (reservation != null) {
                    reservationDAO.creer(reservation);
                    actualiserListeReservations(listView);
                    afficherMessage("Succès", 
                        String.format("Réservation créée pour %s\nMontant total : %.2f€", 
                            nom, reservation.getPrixTotal()));
                    
                    comboSeance.setValue(null);
                    txtNom.clear();
                    txtNbPlaces.clear();
                }
            } catch (NumberFormatException ex) {
                afficherErreur("Erreur", "Le nombre de places doit être un nombre");
            } catch (Exception ex) {
                afficherErreur("Erreur", "Erreur lors de la réservation : " + ex.getMessage());
            }
        });
        
        form.add(new Label("Séance :"), 0, 0);
        form.add(comboSeance, 1, 0);
        form.add(new Label("Nom du client :"), 0, 1);
        form.add(txtNom, 1, 1);
        form.add(new Label("Nombre de places :"), 0, 2);
        form.add(txtNbPlaces, 1, 2);
        form.add(btnReserver, 1, 3);
        
        VBox topBox = new VBox(10, header, listView);
        
        // ✅ ScrollPane pour le formulaire de réservations aussi
        ScrollPane scrollPane = new ScrollPane(form);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(250);
        scrollPane.setStyle("-fx-background: white; -fx-background-color: transparent;");
        
        VBox bottomBox = new VBox(15, scrollPane);
        
        layout.setTop(topBox);
        layout.setBottom(bottomBox);
        
        return new Scene(layout, 1000, 700);
    }
    
    private void actualiserListeReservations(ListView<String> listView) {
        listView.getItems().clear();
        // On lit directement toutes les réservations depuis la base via le DAO
        for (var reservation : reservationDAO.lireTous()) {
            listView.getItems().add(
                String.format("[ID:%d] %s | %s | %d places | %.2f€",
                    reservation.getId(),
                    reservation.getClientNom(),
                    reservation.getSeance().getFilm().getTitre(),
                    reservation.getNbPlaces(),
                    reservation.getPrixTotal())
            );
        }
        if (listView.getItems().isEmpty()) {
            listView.getItems().add("Aucune réservation");
        }
    }
    
    /**
     * ÉCRAN RECETTES
     */
    private Scene creerSceneRecettes(Stage stage) {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #ecf0f1;");
        
        Label titre = new Label("💰 Rapport des Recettes");
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        
        TextArea textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setPrefHeight(400);
        textArea.setStyle("-fx-font-family: monospace; -fx-font-size: 14px;");
        
        StringBuilder rapport = new StringBuilder();
        rapport.append("═══════════════════════════════════════════════\n");
        rapport.append("        RAPPORT DES RECETTES - CineFX\n");
        rapport.append("═══════════════════════════════════════════════\n\n");
        
        // Recettes par réservation (une ligne par réservation réelle)
        rapport.append("📊 RECETTES PAR RÉSERVATION :\n");
        rapport.append("─────────────────────────────────────────────\n");
        for (var reservation : reservationDAO.lireTous()) {
            Seance seance = reservation.getSeance();
            rapport.append(String.format("  • %s - %s : %.2f€\n",
                seance.getFilm().getTitre(),
                seance.getSalle().getNom(),
                reservation.getPrixTotal()));
        }
        
        rapport.append("\n");
        rapport.append("💵 TOTAL GÉNÉRAL : ").append(String.format("%.2f€\n", gestionRecettes.calculerRecettesTotales()));
        rapport.append("\n");
        
        // Statistiques
        rapport.append("📈 STATISTIQUES :\n");
        rapport.append("─────────────────────────────────────────────\n");
        rapport.append(String.format("  • Nombre de réservations : %d\n", 
            reservationDAO.lireTous().size()));
        rapport.append(String.format("  • Nombre de séances : %d\n", 
            seanceDAO.lireTous().size()));
        
        int totalPlaces = 0;
        for (var reservation : reservationDAO.lireTous()) {
            totalPlaces += reservation.getNbPlaces();
        }
        rapport.append(String.format("  • Total de places vendues : %d\n", totalPlaces));
        
        textArea.setText(rapport.toString());
        
        Button btnRetour = new Button("⬅️ Retour au Menu");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px;");
        btnRetour.setPrefWidth(200);
        btnRetour.setOnAction(e -> stage.setScene(creerSceneAccueil(stage)));
        
        layout.getChildren().addAll(titre, textArea, btnRetour);
        
        return new Scene(layout, 1000, 700);
    }
    
    /**
     * Afficher un message
     */
    private void afficherMessage(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Afficher une erreur
     */
    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
