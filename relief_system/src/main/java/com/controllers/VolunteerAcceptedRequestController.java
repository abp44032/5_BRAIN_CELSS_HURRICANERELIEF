package com.controllers;

import java.io.IOException;
import java.util.Optional;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class VolunteerAcceptedRequestController {

    @FXML private Label summaryLabel;
    @FXML private VBox emptyState;
    @FXML private VBox requestCard;
    @FXML private Label requesterLabel;
    @FXML private Label statusLabel;
    @FXML private Label peopleLabel;
    @FXML private Label locationLabel;
    @FXML private Label contactHeading;
    @FXML private Label contactLabel;
    @FXML private Label descriptionLabel;
    @FXML private Button completeButton;

    private EmergencyReliefApplication app;
    private ReliefRequest request;

    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
        request = app.getAcceptedRequest();

        if (request == null) {
            summaryLabel.setText("No accepted request");
            showCard(false);
            return;
        }

        showCard(true);
        summaryLabel.setText(request.getTitleText()
                + " · Urgency " + ReliefRequest.formatEnum(request.getUrgency().toString()));
        requesterLabel.setText(app.getRequesterName(request));
        statusLabel.setText(ReliefRequest.formatEnum(request.getStatus().toString()));
        peopleLabel.setText(request.getPeopleText());
        locationLabel.setText(request.getLocationText());
        descriptionLabel.setText(request.getDescription() == null ? "" : request.getDescription());

        String contact = request.getContactInformation();
        boolean hasContact = contact != null && !contact.isBlank();
        contactLabel.setText(hasContact ? contact : "");
        contactHeading.setVisible(hasContact);
        contactHeading.setManaged(hasContact);
        contactLabel.setVisible(hasContact);
        contactLabel.setManaged(hasContact);
    }

    private void showCard(boolean show) {
        requestCard.setVisible(show);
        requestCard.setManaged(show);
        emptyState.setVisible(!show);
        emptyState.setManaged(!show);
        completeButton.setVisible(show);
        completeButton.setManaged(show);
    }

    @FXML 
    private void markCompleted() throws IOException {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Mark as Completed");
        confirm.setHeaderText(null);
        confirm.setContentText("Mark this request for " + app.getRequesterName(request) + " as completed? This cannot be undone.");
        Optional<ButtonType> answer = confirm.showAndWait();
        if (answer.isEmpty() || answer.get() != ButtonType.OK) {
            return;
        }
        boolean completed = app.completeRequest(request, app.getCurrentUser());
        Alert result;
        if (completed) {
            result = new Alert(Alert.AlertType.INFORMATION);
            result.setTitle("Request Completed");
            result.setContentText("Thank you for helping! You can now accept a new request.");
        } else {
            result = new Alert(Alert.AlertType.ERROR);
            result.setTitle("Could not Complete");
            result.setContentText("This request could not be marked as completed. Please try again.");
        }
        result.setHeaderText(null);
        result.showAndWait();
        if (completed) {
            App.setRoot("VolunteerAcceptedRequest");
        }
    }

    @FXML
    private void browseRequests() throws IOException {
        App.setRoot("BrowseReliefRequest");
    }
}