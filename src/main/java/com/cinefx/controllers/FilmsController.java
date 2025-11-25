package com.cinefx.controllers;

import com.cinefx.CineFXApp;
import com.cinefx.models.Film;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class FilmsController {

    @FXML
    private ListView<String> filmsListView;

    @FXML
    private TextField titreField;

    @FXML
    private TextField genreField;

    @FXML
    private TextField dureeField;

    @FXML
    public void initialize() {
        rafraichirListe();
    }

    @FXML
    private void onAjouter(ActionEvent event) {
        try {
            String titre = titreField.getText();
            String genre = genreField.getText();
            int duree = Integer.parseInt(dureeField.getText());

            Film film = CineFXApp.gestionFilms.ajouterFilm(titre, genre, duree);

            titreField.clear();
            genreField.clear();
            dureeField.clear();

            rafraichirListe();
        } catch (Exception e) {
            // simple: ignorer pour l’instant ou ajouter une alerte plus tard
        }
    }

    @FXML
    private void onRetour(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/cinefx/views/accueil.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    private void rafraichirListe() {
        ObservableList<String> items = FXCollections.observableArrayList();
        for (Film film : CineFXApp.gestionFilms.obtenirTousLesFilms()) {
            items.add(String.format("[%d] %s - %s (%d min)",
                    film.getId(), film.getTitre(), film.getGenre(), film.getDuree()));
        }
        filmsListView.setItems(items);
    }
}
