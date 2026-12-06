package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.DataWriter;
import com.model.EmergencyReliefApplication;
import com.model.User;
import com.model.Location;
import com.model.ReliefRequest;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import java.util.ArrayList;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonType;

/**
 * Controller for the volunteer profile screen.
 * It allows volunteers to view and edit their profile information,
 * including specialty, vehicle, and location, as well as view reviews
 * from completed relief requests.
 */
public class VolunteerProfileController {

    /**
     * Label to display the user's initials.
     */
    @FXML
    private Label initialsLabel;

    /**
     * Label to display the user's full name.
     */
    @FXML
    private Label profileNameLabel;

    /**
     * Label to display the user's username.
     */
    @FXML
    private Label usernameLabel;

    /**
     * Label to display the user's average rating from reviews.
     */
    @FXML
    private Label reviewLabel;

    /**
     * Label to display the user's average rating from reviews.
     */
    @FXML
    private Label averageRatingLabel;

    /**
     * Label to display the user's completed request count.
     */
    @FXML
    private Label completedRequestsLabel;
    
    /**
     * TextField for individual rating from reviews.
     */
    @FXML
    private Label individualRatingLabel;

    /**
     * TextField for the volunteers full name.
     */
    @FXML
    private TextField fullNameField;

    /**
     * TextField for the user's email address.
     */
    @FXML
    private TextField emailField;

    /**
     * TextField for the user's address.
     */
    @FXML
    private TextField addressField;

    private EmergencyReliefApplication app;
    private User currentUser;

    /**
     * text field for the user's specialty.
     */
    @FXML
    private TextField specialtyField;

    /**
     * text field for the user's vehicle.
     */
    @FXML
    private TextField vehicleField;

    /**
     * Initializes the controller by loading the current user's profile information
     * and displaying it in the appropriate fields and labels.
     */
    @FXML
    public void initialize() {
       app = EmergencyReliefApplication.getInstance();
       currentUser = app.getCurrentUser();

        User user = currentUser;

        if (user == null) {
            initialsLabel.setText("--");
            profileNameLabel.setText("No user logged in");
            usernameLabel.setText("");
            fullNameField.setText("");
            emailField.setText("");
            addressField.setText("");
            specialtyField.setText("");
            vehicleField.setText("");
            return;
        }

        String firstName = user.getFirstName();
        String lastName = user.getLastName();
        String fullName = firstName + " " + lastName;

        loadVolunteerReviews();

        String initials = "";

        if (firstName != null && !firstName.isEmpty()) {
            initials += firstName.substring(0, 1);
        }

        if (lastName != null && !lastName.isEmpty()) {
            initials += lastName.substring(0, 1);
        }

        initialsLabel.setText(initials.toUpperCase());
        profileNameLabel.setText(fullName);
        usernameLabel.setText("@" + user.getUsername());
        fullNameField.setText(fullName);
        emailField.setText(user.getEmail());

        if (user.getLocation() != null) {
            addressField.setText(user.getLocation().toString());
        } else {
            addressField.setText("No address provided");
        }

        specialtyField.setText(
                user.getSpecialty() == null ? "" : user.getSpecialty());

        vehicleField.setText(
                user.getVehicle() == null ? "" : user.getVehicle());
    }

    /**
     * Loads the volunteer's reviews and ratings from completed relief requests
     * and updates the display accordingly. If there are no reviews, it shows
     * appropriate messages indicating that.
     */
    private void loadVolunteerReviews() {
        EmergencyReliefApplication app = EmergencyReliefApplication.getInstance();

        ArrayList<ReliefRequest> reviews = app.getVolunteerReviews();

        int completedCount = app.getVolunteerCompletedRequestCount();

        completedRequestsLabel.setText("You have completed " + completedCount + " requests!");

        if (reviews.isEmpty()) {
            averageRatingLabel.setText("No ratings yet");
            reviewLabel.setText("No reviews yet.");
            individualRatingLabel.setText("");
            return;
        }

        double average = app.getVolunteerAverageRating();

        averageRatingLabel.setText(String.format("★ %.1f / 5 ★", average));

        ReliefRequest review = reviews.get(reviews.size() - 1);

        String reviewText = review.getVolunteerReview();

        if (reviewText == null || reviewText.isBlank()) {
            reviewText = "No written review.";
        }

        if (reviewText.length() > 40) {
            reviewText = reviewText.substring(0, 40) + "...";
        }

        reviewLabel.setText(review.getCreatedBy() + ": " + reviewText);

        individualRatingLabel.setText(review.getVolunteerRating() + " / 5 ★");
    }

    /**
     * Displays a dialog with all reviews for the volunteer, including the reviewer's
     * username, rating, and written review. If there are no reviews, it shows a message
     * indicating that.
     */
    @FXML
    private void viewMoreReviews() {
        EmergencyReliefApplication app = EmergencyReliefApplication.getInstance();

        ArrayList<ReliefRequest> reviews = app.getVolunteerReviews();

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Volunteer Reviews");
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        if (reviews.isEmpty()) {
            dialog.setHeaderText("No reviews yet");
            dialog.setContentText("You have not received any reviews yet.");
            dialog.showAndWait();
            return;
        }

        dialog.setHeaderText(String.format("★ %.1f / 5 ★  |  %d reviews",
            app.getVolunteerAverageRating(), reviews.size()));

        VBox reviewsContainer = new VBox(12);
        reviewsContainer.setStyle("-fx-padding: 10;");

        for (ReliefRequest review : reviews) {
            VBox card = new VBox(8);

            card.setStyle(
                "-fx-background-color: #EDF3F9;" +
                "-fx-background-radius: 12;" +
                "-fx-padding: 15;"
            );

            Label username = new Label(review.getCreatedBy());
            username.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-font-size: 15px;" +
                "-fx-text-fill: #0A2540;"
            );

            Label rating = new Label(review.getVolunteerRating() + " / 5 ★");
            rating.setStyle(
                "-fx-text-fill: #5486BA;" +
                "-fx-font-weight: bold;"
            );

            String reviewText = review.getVolunteerReview();

            if (reviewText == null || reviewText.isBlank()) {
                reviewText = "No written review.";
            }

            Label description = new Label(reviewText);
            description.setWrapText(true);

            card.getChildren().addAll(username, rating, description);
            reviewsContainer.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(reviewsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(300);

        dialog.getDialogPane().setContent(scrollPane);
        dialog.getDialogPane().setPrefWidth(400);

        dialog.showAndWait();
    }

    /**
     * handles the action for saving changes made to the volunteer's profile.
     * It updates the user's specialty and vehicle information, saves the changes,
     * and refreshes the profile name label to reflect any changes.
     */
    @FXML
    private void handleSaveChanges() {
        User user = EmergencyReliefApplication.getInstance().getCurrentUser();

        if (user == null) {
            return;
        }

        user.setSpecialty(specialtyField.getText().trim());
        user.setVehicle(vehicleField.getText().trim());

        DataWriter.saveUsers();

        profileNameLabel.setText(
                user.getFirstName() + " " + user.getLastName());
    }


    /**
     * Saves changes made to the volunteer's profile.
     * Validates the full name, updates the user's information,
     * saves the changes, and refreshes the profile labels.
     */
    @FXML
    private void saveChanges() {
        if (currentUser == null) {
            return;
        }

        String[] nameParts = fullNameField.getText().trim().split("\\s+", 2);

        if (nameParts.length < 2) {
            showMessage(
                    Alert.AlertType.ERROR,
                    "Name Needed",
                    "Please enter both a first and last name."
            );
            return;
        }

        currentUser.setFirstName(nameParts[0]);
        currentUser.setLastName(nameParts[1]);
        currentUser.setEmail(emailField.getText().trim());
        currentUser.setSpecialty(specialtyField.getText().trim());
        currentUser.setVehicle(vehicleField.getText().trim());

        String address = addressField.getText().trim();

        if (!address.isEmpty() && !address.equals("No address provided")) {
            currentUser.setLocation(new Location(address, "", "", ""));
        }

        boolean saved = DataWriter.saveUsers();

        if (saved) {
            profileNameLabel.setText(
                    currentUser.getFirstName() + " "
                    + currentUser.getLastName()
            );

            initialsLabel.setText(
                    (currentUser.getFirstName().substring(0, 1)
                    + currentUser.getLastName().substring(0, 1))
                    .toUpperCase()
            );

            showMessage(
                    Alert.AlertType.INFORMATION,
                    "Changes Saved",
                    "Your profile information was saved."
                );
        }
    }


    /**
     * Displays a dialog with the specified message and title.
     * @param type the type of alert (e.g., INFORMATION, ERROR)
     * @param title the title of the alert dialog
     * @param message the message content of the alert dialog
     */
    private void showMessage(
        Alert.AlertType type, String title, String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Handles the action for logging out the current user.
     * It clears the current user from the application and navigates back to the welcome screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void handleLogout() throws IOException {
        app.logout();
        App.setRoot("Welcome");
    }
}
