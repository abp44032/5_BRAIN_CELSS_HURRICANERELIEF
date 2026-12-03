package com.controllers;

import java.io.IOException;

import com.model.EmergencyReliefApplication;

import com.hurricane.App;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;


public class VictimHomeController {

    private EmergencyReliefApplication app;

    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
    }

   @FXML
    private void openCreateRequest() throws IOException {
     App.setRoot("CreateReliefRequest");
    }

    @FXML
    private void openShelters() throws IOException {
       App.setRoot("BrowseShelters");
    }

    @FXML
    private void openRequestDetails() throws IOException {
     App.setRoot("ViewReliefRequest");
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

}