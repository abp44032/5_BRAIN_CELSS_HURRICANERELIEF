package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

/**
 * Controller for the victim's home screen in the emergency relief application.
 * It displays the user's active relief request, if any, and provides options
 * to create a new request, view shelters, mark themselves as safe, and contact
 * their assigned volunteer.
 */
public class VictimHomeController {

    private EmergencyReliefApplication app;
    private ReliefRequest activeRequest;

    @FXML private Group activeRequestCard;
    @FXML private Label requestTitleLabel;
    @FXML private Label requestStatusLabel;
    @FXML private Label requestMessageLabel;
    @FXML private Label noRequestLabel;

    /**
     * Initializes the controller by loading the user's active relief request
     * and updating the display accordingly. If there is no active request,
     * it shows a message indicating that.
     */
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

    /**
     * Navigates the user to the Create Relief Request screen.
     * @throws IOException if navigation fails
     */
   @FXML
    private void openCreateRequest() throws IOException {
     App.setRoot("CreateReliefRequest");
    }

    /**
     * Navigates the user to the Browse Shelters screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void openShelters() throws IOException {
       App.setRoot("BrowseShelters");
    }

    /**
     * Navigates the user to the View Relief Request screen to see details of their active request.
     * @throws IOException if navigation fails
     */
    @FXML
    private void openRequestDetails() throws IOException {
     App.setRoot("ViewReliefRequest");
    }

    /**
     * Marks the user as safe in the system and shows a confirmation alert.
     */
    @FXML
    private void markSafe() {
        app.markSafe();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Safety Status");
        alert.setHeaderText(null);
        alert.setContentText("You have been marked as safe.");
        alert.showAndWait();
    }

    /**
     * Displays an alert with information about the user's assigned volunteer.
     * If there is no active request or no volunteer has accepted the request,
     * it informs the user accordingly.
     */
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

    /**
     * Navigates the user to the My Requests screen to view all their relief requests.
     * @throws IOException if navigation fails
     */
    @FXML
    private void openMyRequests() throws IOException {
        App.setRoot("MyRequests");
    }
    
    /**
     * Formats an enum value to a more user-friendly string by replacing underscores
     * with spaces and capitalizing the first letter of each word.
     * @param value the enum value to format
     * @return a formatted string representation of the enum value
     */
    private String formatEnum(String value) {
        String text = value.replace("_", " ").toLowerCase();
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

}