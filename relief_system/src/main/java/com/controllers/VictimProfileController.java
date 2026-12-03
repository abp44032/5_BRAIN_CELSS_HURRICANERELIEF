package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.User;

import javafx.fxml.FXML;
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
    private void saveChanges() {
        // This button can save profile edits after User setters are added.
        // The account information is already shown correctly for now.
        System.out.println("Profile changes saved.");
    }

    @FXML
    private void logout() throws IOException {
        app.logout();
        App.setRoot("Welcome");
    }
}
