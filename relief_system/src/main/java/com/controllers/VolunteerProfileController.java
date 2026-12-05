package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.DataWriter;
import com.model.EmergencyReliefApplication;
import com.model.User;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class VolunteerProfileController {

    @FXML
    private Label initialsLabel;

    @FXML
    private Label profileNameLabel;

    @FXML
    private Label usernameLabel;

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField specialtyField;

    @FXML
    private TextField vehicleField;

    @FXML
    public void initialize() {
        EmergencyReliefApplication app =
                EmergencyReliefApplication.getInstance();

        User user = app.getCurrentUser();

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

    @FXML
    private void handleLogout() throws IOException {
        App.setRoot("Welcome");
    }
}
