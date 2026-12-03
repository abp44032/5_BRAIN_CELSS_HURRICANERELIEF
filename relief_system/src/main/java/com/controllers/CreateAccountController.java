package com.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import com.model.Location;
import java.util.Optional;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.User;

public class CreateAccountController {

    private static final int MIN_PASSWORD_LENGTH = 4;

    @FXML
    private TextField emailField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameField;

    @FXML 
    private Button victimButton;

    @FXML 
    private Button volunteerButton;

    @FXML 
    private Label lbl_error;

    private String selectedRole;

    @FXML
    private Label locationStatusLabel;

    private Location selectedLocation;

    @FXML
    private void enterAddressManually() {
    TextInputDialog dialog = new TextInputDialog();
    dialog.setTitle("Enter Address");
    dialog.setHeaderText("Where are you located?");
    dialog.setContentText("Address:");

    Optional<String> result = dialog.showAndWait();

    if (result.isPresent() && !result.get().trim().isEmpty()) {
        String address = result.get().trim();

        selectedLocation = new Location(address, "", "", "");
        locationStatusLabel.setText("Location selected: " + address);
    }
}

    @FXML
    private void useCurrentLocation() {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Current Location");
    alert.setHeaderText(null);
    alert.setContentText(
            "Current GPS location is not available on this desktop version. "
            + "Please use Enter Address Manually."
    );
    alert.showAndWait();
}

    @FXML
    private void pickVictim() {
        selectRole(User.RESIDENT, victimButton, volunteerButton);
    }

    @FXML
    private void pickVolunteer() {
        selectRole(User.VOLUNTEER, volunteerButton, victimButton);
    }

    private void selectRole(String role, Button picked, Button other) {
        selectedRole = role;
        other.getStyleClass().remove("role-button-selected");
        if (!picked.getStyleClass().contains("role-button-selected")) {
            picked.getStyleClass().add("role-button-selected");
        }
    }

    @FXML
    private void createAccount() throws IOException {
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String email = emailField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
            lbl_error.setText("Please fill in every field.");
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            lbl_error.setText("Enter a valid email address.");
            return;
        }

        if(password.length() < MIN_PASSWORD_LENGTH) {
            lbl_error.setText("Password must be at least " + MIN_PASSWORD_LENGTH + " characters.");
            return;
        }

        if (selectedRole == null) {
            lbl_error.setText("Choose if you are a Victim or a Volunteer.");
            return;
        }

        EmergencyReliefApplication app = EmergencyReliefApplication.getInstance();
       User user = app.createAccount(
        firstName,
        lastName,
        username,
        password,
        email,
        selectedRole,
        null,
        selectedLocation,
        selectedLocation != null
);

        if (user == null) {
            lbl_error.setText("That username is already taken");
            return;
        }

        app.login(username, password);
        App.goToHome(user.getRole());
    }
}