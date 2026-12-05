package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MyRequestsController {

    @FXML private VBox requestsContainer;
    @FXML private Label noRequestsLabel;

    @FXML
    public void initialize() {
        loadRequests();
    }

    private void loadRequests() {
        requestsContainer.getChildren().clear();

        var requests = EmergencyReliefApplication
                .getInstance().getMyRequests();

        if (requests.isEmpty()) {
            noRequestsLabel.setVisible(true);
            return;
        }

        noRequestsLabel.setVisible(false);

        for (ReliefRequest request : requests) {
            requestsContainer.getChildren().add(createRequestCard(request));
        }
    }

    private VBox createRequestCard(ReliefRequest request) {
        VBox card = new VBox(10);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 15;" +
            "-fx-border-color: #D5E0EA;" +
            "-fx-border-radius: 15;" +
            "-fx-padding: 18;"
        );

        Label title = new Label(
            request.getType().toString().replace("_", " ")
        );
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label status = new Label(
            "Status: " + request.getStatus().toString().replace("_", " ")
        );

        Label severity = new Label(
            "Severity: " + request.getSeverity().toString()
        );

        Label urgency = new Label(
            "Urgency: " + request.getUrgency().toString()
        );

        Label description = new Label(request.getDescription());
        description.setWrapText(true);

        Button viewButton = new Button("View Details");

        viewButton.setStyle(
            "-fx-background-color: #5486BA;" +
            "-fx-background-radius: 12;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        );
        
        viewButton.setOnAction(event -> {
            EmergencyReliefApplication.getInstance()
                    .setSelectedRequest(request);

            try {
                App.setRoot("ViewReliefRequest");
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        card.getChildren().addAll(
            title, status, severity, urgency, description, viewButton
        );

        return card;
    }

    @FXML
    private void goBack() throws IOException {
        App.setRoot("VictimHome");
    }
}
