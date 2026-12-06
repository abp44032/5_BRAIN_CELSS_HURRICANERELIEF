package com.controllers;

import java.io.IOException;

import javafx.fxml.FXML;
import com.hurricane.App;

/**
 * Controller for the splash screen of the application.
 * It provides functionality to navigate to the login screen.
 */
public class SplashController {

    /**
     * Navigates the user to the login screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void openLogin() throws IOException {
        App.setRoot("login");
    }
}