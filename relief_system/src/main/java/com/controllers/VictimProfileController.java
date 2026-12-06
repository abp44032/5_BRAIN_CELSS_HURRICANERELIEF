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

public class VictimProfileController {

    @FXML
    private Label initialsLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label usernameLabel;

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField emergencyContactNameField;

    @FXML
    private TextField emergencyContactPhoneField;

    private EmergencyReliefApplication app;
    private User currentUser;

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

    @FXML
    private void handleLogout() throws IOException {
        App.logout();
    }
}
