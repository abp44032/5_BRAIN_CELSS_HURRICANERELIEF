package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert;
import com.model.RequestStatus;

/**
 * Controller for managing and displaying the user's relief requests.
 * It provides functionality to view request details, submit reviews for
 * completed requests, and navigate back to the victim home screen.
 */
public class MyRequestsController {

    @FXML private VBox requestsContainer;
    @FXML private Label noRequestsLabel;

    /**
     * Initializes the controller by loading the user's relief requests.
     */
    @FXML
    public void initialize() {
        loadRequests();
    }

    /**
     * Loads the user's relief requests and updates the display.
     * If there are no requests, it shows a message indicating that.
     */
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

    /**
     * Creates a visual card representation of a relief request.
     * @param request the relief request to display
     * @return a VBox containing the request information and actions
     */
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

        // If the request is completed and has an accepted volunteer, show the review button
        if (request.getStatus() == RequestStatus.COMPLETED
        && request.getAcceptedBy() != null
        && !request.getAcceptedBy().isBlank()) {

            if (request.hasVolunteerReview()) {
                Label reviewedLabel = new Label("Review Submitted ✓");

                reviewedLabel.setStyle(
                    "-fx-text-fill: #5486BA;" +
                    "-fx-font-weight: bold;"
                );

                card.getChildren().add(reviewedLabel);
            } else {
                 Button reviewButton = new Button("Review Volunteer");

                reviewButton.setStyle(
                    "-fx-background-color: #5486BA;" +
                    "-fx-background-radius: 12;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-cursor: hand;"
                );

            reviewButton.setOnAction(event -> showReviewDialog(request)
            );

            card.getChildren().add(reviewButton);
            }
        }
        return card;
    }

    /**
     * Navigates the user back to the victim home screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void goBack() throws IOException {
        App.setRoot("VictimHome");
    }

    /**
     * Displays a dialog for the user to submit a review for a completed
     * relief request. The user can select a rating and optionally write
     * a review. The review is saved if submitted successfully.
     * @param request the relief request for which the review is being submitted
     */
    private void showReviewDialog(ReliefRequest request) {
        Dialog<ButtonType> dialog = new Dialog<>();

        dialog.setTitle("Review Volunteer");
        dialog.setHeaderText(
            "How was your experience with " +
            request.getAcceptedBy() + "?"
        );

        ButtonType submitButton = new ButtonType(
            "Submit Review", ButtonBar.ButtonData.OK_DONE
        );

        dialog.getDialogPane().getButtonTypes().addAll(
            submitButton, ButtonType.CANCEL
        );

        Label ratingLabel = new Label("Select a rating:");

        
        ComboBox<Integer> ratingBox = new ComboBox<>();
        ratingBox.getItems().addAll(1, 2, 3, 4, 5);
        ratingBox.setPromptText("Select 1–5 stars");
        ratingBox.setMaxWidth(Double.MAX_VALUE);

        Label reviewLabel = new Label("Write a review (optional):");

        TextArea reviewArea = new TextArea();
        reviewArea.setPromptText("Share your experience...");
        reviewArea.setWrapText(true);
        reviewArea.setPrefRowCount(4);

        VBox content = new VBox(10);
        content.getChildren().addAll(
            ratingLabel, ratingBox, reviewLabel, reviewArea
        );

        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().setPrefWidth(380);

        dialog.getDialogPane()
            .lookupButton(submitButton)
            .disableProperty()
            .bind(ratingBox.valueProperty().isNull());

        dialog.showAndWait().ifPresent(result -> {
            if (result == submitButton) {

                boolean saved = EmergencyReliefApplication
                    .getInstance()
                    .submitVolunteerReview(
                        request,
                        ratingBox.getValue(),
                        reviewArea.getText()
                    );

                // Show an alert based on whether the review was saved successfully
                if (saved) {
                    Alert alert = new Alert(
                        Alert.AlertType.INFORMATION
                    );

                    alert.setTitle("Review Submitted");
                    alert.setHeaderText(null);
                    alert.setContentText(
                        "Thank you for reviewing your volunteer!"
                    );
                    alert.showAndWait();

                    loadRequests();

                } else {
                    Alert alert = new Alert(
                        Alert.AlertType.ERROR
                    );

                    alert.setTitle("Unable to Submit Review");
                    alert.setHeaderText(null);
                    alert.setContentText(
                        "Your review could not be saved."
                    );
                alert.showAndWait();
                }
            }
        });
    }
}
