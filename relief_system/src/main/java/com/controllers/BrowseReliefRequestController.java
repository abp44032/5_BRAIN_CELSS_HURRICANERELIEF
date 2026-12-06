package com.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;
import com.model.UrgencyLevel;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * Controller for browsing available relief requests.
 * Displays open requests and allows volunteers to view request details.
 */

public class BrowseReliefRequestController {

    @FXML private Label openCountLabel;
    @FXML private VBox requestList;

    private EmergencyReliefApplication app;

    /**
     * Initializes the screen by loading all open relief requests
     * Updates the open request count and displays an empty message if there are no requests available
     */
    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
        ArrayList<ReliefRequest> openRequests = app.getOpenRequests();

        openCountLabel.setText("Open Requests (" + openRequests.size() + ")");

        if (openRequests.isEmpty()) {
            Label empty = new Label("No open requests right now. Check back soon.");
            empty.setWrapText(true);
            empty.setStyle("-fx-font-size: 15px; -fx-text-fill: #34495E;");
            requestList.getChildren().add(empty);
            return;
        }

        for (ReliefRequest request : openRequests) {
            requestList.getChildren().add(makeCard(request));
        }
    }

    /**
     * Shows the requester name, urgency, request type, people, pets, and location.
     * @param request the relief request to display
     * @return a VBox containing the request information
     */
    private VBox makeCard(ReliefRequest request) {
        Label name = new Label(app.getRequesterName(request));
        name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #0A2540;");

        Label urgency = new Label(ReliefRequest.formatEnum(request.getUrgency().toString()));
        urgency.setStyle(getUrgencyStyle(request.getUrgency()));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox topRow = new HBox(8, name, spacer, urgency);
        topRow.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label(request.getTitleText());
        title.setStyle("-fx-font-size: 13px; -fx-text-fill: #0A2540;");

        Label details = new Label(request.getPeopleText() + "  ·  " + request.getLocationText());
        details.setWrapText(true);
        details.setStyle("-fx-font-size: 11px; -fx-text-fill: #34495E;");

        VBox card = new VBox(6, topRow, title, details);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 20;" +
            "-fx-border-color: #E0E4E8;" +
            "-fx-border-radius: 20;" +
            "-fx-padding: 14 16 14 16;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 5, 0, 0, 3);"
        );

        card.setOnMouseClicked(event -> openRequest(request));
        return card;
    }

    /**
     * Returns the visual style for an urgency label.
     * @param urgency the urgency level of the request
     * @return the CSS style string for the urgency label
     */
    private String getUrgencyStyle(UrgencyLevel urgency) {
        boolean low = urgency == UrgencyLevel.LOW;
        return "-fx-background-color: " + (low ? "#D7E8D0" : "#E9C1C5") + ";" +
               "-fx-border-color: " + (low ? "#A5B99D" : "#C9A5AA") + ";" +
               "-fx-text-fill: " + (low ? "#31513A" : "#633B42") + ";" +
               "-fx-background-radius: 16;" +
               "-fx-border-radius: 16;" +
               "-fx-padding: 1 10 1 10;" +
               "-fx-font-size: 11px;";
    }
    
    /**
     * Opens the selected relief request's details screen.
     * Stores the selected request and sets the screen to return to.
     * @param request the relief request selected by the volunteer
     */
    private void openRequest(ReliefRequest request) {
        app.setSelectedRequest(request);
        VolunteerRequestDetailsController.backScreen = "BrowseReliefRequest";
        try {
            App.setRoot("VolunteerRequestDetails");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}