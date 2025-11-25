package com.cinefx.controllers;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AccueilController {

    @FXML
    private void onFilms(ActionEvent event) throws IOException {
        changerScene(event, "/com/cinefx/views/films.fxml");
    }

    @FXML
    private void onSeances(ActionEvent event) throws IOException {
        changerScene(event, "/com/cinefx/views/seances.fxml");
    }

    @FXML
    private void onReservations(ActionEvent event) throws IOException {
        changerScene(event, "/com/cinefx/views/reservations.fxml");
    }

    @FXML
    private void onQuitter(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
    }

    private void changerScene(ActionEvent event, String fxmlPath) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
