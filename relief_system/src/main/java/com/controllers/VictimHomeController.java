package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;


public class VictimHomeController {

    private EmergencyReliefApplication app;
    private ReliefRequest activeRequest;

    @FXML private Group activeRequestCard;
    @FXML private Label requestTitleLabel;
    @FXML private Label requestStatusLabel;
    @FXML private Label requestMessageLabel;
    @FXML private Label noRequestLabel;

    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
        activeRequest = app.getActiveRequest();

        if (activeRequest == null) {
            activeRequestCard.setVisible(false);
            noRequestLabel.setVisible(true);
            return;
        }

        activeRequestCard.setVisible(true);
        noRequestLabel.setVisible(false);

        requestTitleLabel.setText(formatEnum(activeRequest.getType().toString()) + " · " + formatEnum(activeRequest.getSeverity().toString()));
        requestStatusLabel.setText(formatEnum(activeRequest.getStatus().toString()));
        if (activeRequest.getAcceptedBy() != null && !activeRequest.getAcceptedBy().isBlank()) {
            requestMessageLabel.setText(activeRequest.getAcceptedBy() + " accepted your request.");
        } else {
            requestMessageLabel.setText("Waiting for a volunteer to accept your request.");
        }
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
        String message;
        if(activeRequest == null) {
            message = "You do not have an active request.";
        } else if (activeRequest.getAcceptedBy() == null || activeRequest.getAcceptedBy().isBlank()) {
            message = "No volunteer has accepted your request yet.";
        } else {
            message = "Your volunteer is " + activeRequest.getAcceptedBy() + ".";
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Volunteer Contact");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void openMyRequests() throws IOException {
        App.setRoot("MyRequests");
    }
    
    private String formatEnum(String value) {
        String text = value.replace("_", " ").toLowerCase();
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

}