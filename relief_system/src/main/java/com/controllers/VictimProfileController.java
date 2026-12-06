package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.User;
import com.model.DataWriter;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Controller for the victim profile screen.
 * It allows victims to view and edit their profile information,
 * including emergency contact details, and to log out of the application.
 */
public class VictimProfileController {

    /**
     * Label to display the user's initials.
     */
    @FXML
    private Label initialsLabel;

    /**
     * Label to display the user's full name.
     */
    @FXML
    private Label nameLabel;

    /**
     * Label to display the user's username.
     */
    @FXML
    private Label usernameLabel;

    /**
     * TextField for the user's full name.
     */
    @FXML
    private TextField fullNameField;

    /**
     * TextField for the user's email address.
     */
    @FXML
    private TextField emailField;

    /**
     * TextField for the user's emergency contact name.
     */
    @FXML
    private TextField addressField;

    /**
     * TextField for the user's emergency contact name.
     */
    @FXML
    private TextField emergencyContactNameField;

    /**
     * TextField for the user's emergency contact phone number.
     */
    @FXML
    private TextField emergencyContactPhoneField;

    private EmergencyReliefApplication app;
    private User currentUser;

    /**
     * Initializes the controller by loading the current user's profile information
     * and displaying it in the appropriate fields and labels.
     */
    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
        currentUser = app.getCurrentUser();

        if (currentUser == null) {
            return;
        }

        String fullName = currentUser.getFirstName()
                + " " + currentUser.getLastName();

        nameLabel.setText(fullName);
        usernameLabel.setText("@" + currentUser.getUsername());
        fullNameField.setText(fullName);
        emailField.setText(currentUser.getEmail());

        emergencyContactNameField.setText(
            currentUser.getEmergencyContactName() == null
                ? ""
                : currentUser.getEmergencyContactName()
            );

        emergencyContactPhoneField.setText(
            currentUser.getEmergencyContactPhone() == null
                ? ""
                : currentUser.getEmergencyContactPhone()
            );

        String initials = currentUser.getFirstName().substring(0, 1)
                + currentUser.getLastName().substring(0, 1);
        initialsLabel.setText(initials.toUpperCase());

        if (currentUser.getLocation() != null) {
            addressField.setText(currentUser.getLocation().toString());
        } else {
            addressField.setText("No address saved");
        }
    }

    /**
     * Adds an emergency contact for the user. Validates that both the contact name
     * and phone number are provided, saves the information, and displays an alert
     * indicating success or failure.
     */
    @FXML
    private void addEmergencyContact() {
        String contactName = emergencyContactNameField.getText().trim();
        String contactPhone = emergencyContactPhoneField.getText().trim();

            Alert alert;

        if (contactName.isEmpty() || contactPhone.isEmpty()) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Missing Contact Information");
            alert.setHeaderText(null);
            alert.setContentText(
                "Please enter both an emergency contact name and phone number."
            );
            alert.showAndWait();
            return;
        }

        currentUser.setEmergencyContactName(contactName);
        currentUser.setEmergencyContactPhone(contactPhone);

        boolean saved = DataWriter.saveUsers();

        if (saved) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Emergency Contact Added");
            alert.setHeaderText(null);
            alert.setContentText(
                "Your emergency contact was added and saved successfully."
            );
        } else {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Save Failed");
            alert.setHeaderText(null);
            alert.setContentText(
                "Your emergency contact could not be saved."
            );
        }

        alert.showAndWait();
    }

    /**
     * Saves any changes made to the user's profile, including emergency contact information.
     * Displays an alert indicating whether the save was successful or not.
     */
    @FXML
    private void saveChanges() {
        currentUser.setEmergencyContactName(emergencyContactNameField.getText().trim());

        currentUser.setEmergencyContactPhone(emergencyContactPhoneField.getText().trim());

        boolean saved = DataWriter.saveUsers();

        Alert alert;

        if (saved) {
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Changes Saved");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Your emergency contact was added and your profile changes were saved."
            );
        } else {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Save Failed");
            alert.setHeaderText(null);
            alert.setContentText(
                "Your changes could not be saved. Please try again."
            );
        }

        alert.showAndWait();
    }

    /**
     * Logs the user out of the application and navigates back to the login screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void handleLogout() throws IOException {
        App.logout();
    }
}
