package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;
import com.model.RequestStatus;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class VolunteerRequestDetailsController {

    public static String backScreen = "VolunteerHome";

    @FXML private Label summaryLabel;
    @FXML private Label requesterLabel;
    @FXML private Label statusLabel;
    @FXML private Label peopleLabel;
    @FXML private Label locationLabel;
    @FXML private Label descriptionLabel;
    @FXML private Button acceptButton;

    private EmergencyReliefApplication app;
    private ReliefRequest request;

    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
        request = app.getSelectedRequest();

        if (request == null) {
            summaryLabel.setText("No request selected");
            acceptButton.setDisable(true);
            return;
        }

        summaryLabel.setText(request.getTitleText()
                + " · Urgency " + ReliefRequest.formatEnum(request.getUrgency().toString()));
        requesterLabel.setText(app.getRequesterName(request));
        statusLabel.setText(ReliefRequest.formatEnum(request.getStatus().toString()));
        peopleLabel.setText(request.getPeopleText());
        locationLabel.setText(request.getLocationText());
        descriptionLabel.setText(request.getDescription() == null ? "" : request.getDescription());

        boolean notAccepted = request.getAcceptedBy() == null || request.getAcceptedBy().isBlank();
        acceptButton.setDisable(request.getStatus() != RequestStatus.RECEIVED || !notAccepted);
        if (app.getAcceptedRequest() != null) {
            acceptButton.setDisable(true);
            acceptButton.setText("You already have a request");
        }
    }

    @FXML
    private void acceptRequest() throws IOException {
        boolean accepted = app.acceptRequest(request, app.getCurrentUser());

        Alert alert;
        if (accepted) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Request Accepted");
            alert.setContentText("You accepted this request. "
                    + app.getRequesterName(request) + " will see that you're on the way.");
        } else {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Could Not Accept");
            alert.setContentText("This request could not be accepted. "
                    + "It may have already been accepted by another volunteer.");
        }
        alert.setHeaderText(null);
        alert.showAndWait();

        if (accepted) {
            App.setRoot(backScreen);
        }
    }

    @FXML
    private void goBack() throws IOException {
        App.setRoot(backScreen);
    }
}