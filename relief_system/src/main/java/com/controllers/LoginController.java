
package com.controllers;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import com.hurricane.App;
import com.model.*;

/**
 * Handles user login, input validation, and navigation to the appropriate
 * home screen based on the user's role.
 */
public class LoginController {

    /**
     * Text field for the user's username.
     */
    @FXML
    private Button btn_login;

    /**
     * Text field for the user's password.
     */
    @FXML
    private TextField txt_password;

    /**
     * Text field for the user's username.
     */
    @FXML
    private TextField txt_username;

    /**
     * Navigates the user back to the home screen.
     * @param event the action event triggered by the back button
     * @throws IOException if navigation fails
     */
    @FXML
    void back(ActionEvent event) throws IOException {
        App.setRoot("home");
    }

    /**
     * Validates the user's login credentials and navigates to the appropriate
     * home screen based on the user's role.
     * @param event the action event triggered by the login button
     * @throws IOException if navigation fails
     */
    @FXML
    void login (ActionEvent event) throws IOException {
        String username = txt_username.getText();
        String password = txt_password.getText();

        EmergencyReliefApplication app = EmergencyReliefApplication.getInstance();
        if(app.login(username, password)) {
            App.goToHome(app.getCurrentUser().getRole());
        }
    }
}
