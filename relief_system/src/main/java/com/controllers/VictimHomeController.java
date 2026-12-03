package com.controllers;

import java.io.IOException;

import com.model.EmergencyReliefApplication;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class VictimHomeController {

    private EmergencyReliefApplication app;

    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
    }

    @FXML
    private void openCreateRequest(ActionEvent event) throws IOException {
        switchScene(event, "CreateReliefRequest.fxml");
    }

    @FXML
    private void openShelters(ActionEvent event) throws IOException {
        switchScene(event, "BrowseShelters.fxml");
    }

    @FXML
    private void openRequestDetails(ActionEvent event) throws IOException {
        switchScene(event, "ViewReliefRequest.fxml");
    }

    @FXML
    private void markSafe() {
        app.markSafe();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Safety Status");
        alert.setHeaderText(null);
        alert.setContentText("You have been marked as safe.");
        alert.showAndWait();
    }

    @FXML
    private void callVolunteer() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Volunteer Contact");
        alert.setHeaderText(null);
        alert.setContentText(
                "Your volunteer is Ben. They are currently on the way."
        );
        alert.showAndWait();
    }

    private void switchScene(ActionEvent event, String screenName)
            throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("/com/views/" + screenName)
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setScene(new Scene(root));
        stage.show();
    }
}