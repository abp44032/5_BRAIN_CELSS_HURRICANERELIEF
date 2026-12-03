package com.controllers;

import javafx.fxml.FXML;
import javafx.scene.web.WebView;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;

public class ViewReliefRequestController {

    // Map
    @FXML
    private WebView mapView;

    // Timeline Circles
    @FXML private Circle receivedCircle;
    @FXML private Circle acceptedCircle;
    @FXML private Circle progressCircle;
    @FXML private Circle completedCircle;

    // Timeline Labels
    @FXML private Label receivedLabel;
    @FXML private Label acceptedLabel;
    @FXML private Label progressLabel;
    @FXML private Label completedLabel;

    // Timeline Lines
    @FXML private Line receivedAcceptedLine;
    @FXML private Line acceptedProgressLine;
    @FXML private Line progressCompletedLine;

    // Timeline Colors
    private final Color COMPLETED_COLOR = Color.web("#0A3555");
    private final Color CURRENT_COLOR = Color.web("#5486BA");
    private final Color WAITING_COLOR = Color.web("#8FB5D8");

    @FXML
    public void initialize() {

        // Load Map
        if (mapView != null) {
            var mapResource = getClass().getResource(
                "/com/hurricane/map.html"
            );

            if (mapResource != null) {
                mapView.getEngine().load(mapResource.toExternalForm());
            }
        }

        // Initial Timeline Status
        updateStatus("IN_PROGRESS");
    }

    // Update Timeline Based on Request Status
    public void updateStatus(String status) {

        Circle[] circles = {
            receivedCircle,
            acceptedCircle,
            progressCircle,
            completedCircle
        };

        Label[] labels = {
            receivedLabel,
            acceptedLabel,
            progressLabel,
            completedLabel
        };

        Line[] lines = {
            receivedAcceptedLine,
            acceptedProgressLine,
            progressCompletedLine
        };

        int currentStage;

        switch (status.toUpperCase()) {

            case "RECEIVED":
                currentStage = 0;
                break;

            case "ACCEPTED":
                currentStage = 1;
                break;

            case "IN_PROGRESS":
                currentStage = 2;
                break;

            case "COMPLETED":
                currentStage = 3;
                break;

            default:
                currentStage = 0;
                break;
        }

        // Update Circles and Labels
        for (int i = 0; i < circles.length; i++) {

            if (circles[i] == null || labels[i] == null) {
                System.out.println(
                    "Missing timeline element at position " + i
                );
                continue;
            }

            if (i < currentStage) {

                // Completed
                circles[i].setFill(COMPLETED_COLOR);
                circles[i].setStroke(COMPLETED_COLOR);
                labels[i].setTextFill(COMPLETED_COLOR);

            } else if (i == currentStage) {

                // Current
                circles[i].setFill(CURRENT_COLOR);
                circles[i].setStroke(CURRENT_COLOR);
                labels[i].setTextFill(COMPLETED_COLOR);

            } else {

                // Waiting
                circles[i].setFill(Color.WHITE);
                circles[i].setStroke(WAITING_COLOR);
                labels[i].setTextFill(WAITING_COLOR);
            }
        }

        // Update Connecting Lines
        for (int i = 0; i < lines.length; i++) {

            if (lines[i] != null) {

                if (i < currentStage) {
                    lines[i].setStroke(COMPLETED_COLOR);
                } else {
                    lines[i].setStroke(WAITING_COLOR);
                }
            }
        }
    }
}
