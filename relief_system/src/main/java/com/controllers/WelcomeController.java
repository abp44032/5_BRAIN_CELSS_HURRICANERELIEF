package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

/**
 * Controller for the welcome screen of the application.
 * It handles user login and navigation to account creation.
 */
public class WelcomeController {

    /**
     * TextField for the user's password.
     */
    @FXML
    private TextField txt_password;

    /**
     * TextField for the user's username.
     */
    @FXML
    private TextField txt_user_name;

    /**
     * Label to display error messages related to login.
     */
    @FXML 
    private Label lbl_error;

    /**
     * Navigates the user to the account creation screen.
     * @param event the action event triggered by the create account button
     * @throws IOException if navigation fails
     */
    @FXML
    void createAccount(ActionEvent event) throws IOException {
        App.setRoot("CreateAccount");
    }

    /**
     * Validates the user's login credentials and navigates to the appropriate
     * home screen based on the user's role.
     * @param event the action event triggered by the login button
     * @throws IOException if navigation fails
     */
    @FXML
    void login(ActionEvent event) throws IOException {
        String username = txt_user_name.getText();
        String password = txt_password.getText();

        if(username.isEmpty() || password.isEmpty()) {
            lbl_error.setText("Enter your username and password.");
            return;
        }

        EmergencyReliefApplication app = EmergencyReliefApplication.getInstance();
        if(app.login(username, password)) {
            lbl_error.setText("");
            App.goToHome(app.getCurrentUser().getRole());
        } else {
            lbl_error.setText("Incorrect username or password.");
            txt_password.clear();
        }
    }

}
