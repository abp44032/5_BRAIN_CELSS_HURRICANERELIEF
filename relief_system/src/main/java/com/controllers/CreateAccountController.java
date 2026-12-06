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

/**
 * Handles user registration, role selection, location selection,
 * input validation, and account creation.
 */
public class CreateAccountController {

    /**
     * Minimum number of characters required for a user password.
     */
    private static final int MIN_PASSWORD_LENGTH = 4;

    /** Text field for the user's email address. */
    @FXML
    private TextField emailField;

    /** Text field for the user's first name. */
    @FXML
    private TextField firstNameField;

    /** Text field for the user's last name. */
    @FXML
    private TextField lastNameField;

    /** Password field for the user's password. */
    @FXML
    private PasswordField passwordField;

    /** Text field for the user's chosen username. */
    @FXML
    private TextField usernameField;

    /** Button used to select the victim role. */
    @FXML 
    private Button victimButton;

    /** Button used to select the volunteer role. */
    @FXML 
    private Button volunteerButton;

    /** Label used to display account creation errors. */
    @FXML 
    private Label lbl_error;

    /** Stores the role selected by the user. */
    private String selectedRole;

    /** Label displaying the user's selected location. */
    @FXML
    private Label locationStatusLabel;

    /** Stores the location selected during account creation. */
    private Location selectedLocation;

    /**
     * Opens a dialog allowing the user to manually enter an address.
     * Saves the entered address as the selected location and updates
     * the location status label.
     */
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

    /**
     * Displays a message explaining that GPS location is unavailable
     * in the desktop version and directs the user to enter an address
     * manually.
     */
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

    /**
     * Selects the victim role for the new account.
     */
    @FXML
    private void pickVictim() {
        selectRole(User.RESIDENT, victimButton, volunteerButton);
    }

    /**
     * Selects the volunteer role for the new account.
     */
    @FXML
    private void pickVolunteer() {
        selectRole(User.VOLUNTEER, volunteerButton, victimButton);
    }

    /**
    * Updates the selected account role and changes the button
     * appearance to indicate which role is selected.
     *
     * @param role the role selected by the user
     * @param picked the button representing the selected role
     * @param other the button representing the unselected role
     */
    private void selectRole(String role, Button picked, Button other) {
        selectedRole = role;
        other.getStyleClass().remove("role-button-selected");
        if (!picked.getStyleClass().contains("role-button-selected")) {
            picked.getStyleClass().add("role-button-selected");
        }
    }

    /**
     * Validates the registration information and creates a new user
     * account. Checks required fields, email format, password length,
     * and role selection before registering and logging in the user.
     *
     * @throws IOException if navigation to the user's home screen fails
     */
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