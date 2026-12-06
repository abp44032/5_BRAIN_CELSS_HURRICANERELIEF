package com.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import com.hurricane.App;

public class HomeController {

    /**
     * Navigates the user to the login screen.
     * @throws IOException
     */
   @FXML
    private void goToLogin() throws IOException {
        App.setRoot("login");
    }
}
