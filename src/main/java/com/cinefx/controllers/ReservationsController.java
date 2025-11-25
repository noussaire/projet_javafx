package com.cinefx.controllers;

import com.cinefx.CineFXApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;

public class ReservationsController {

    @FXML
    private ListView<String> reservationsListView;

    @FXML
    public void initialize() {
        rafraichirListe();
    }

    @FXML
    private void onRetour(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/cinefx/views/accueil.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    private void rafraichirListe() {
        ObservableList<String> items = FXCollections.observableArrayList();
        CineFXApp.gestionReservations.obtenirToutesLesReservations().forEach(r -> items.add(r.toString()));
        if (items.isEmpty()) {
            items.add("Aucune réservation");
        }
        reservationsListView.setItems(items);
    }
}
