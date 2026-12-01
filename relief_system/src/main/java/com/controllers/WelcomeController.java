package com.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import com.hurricane.App;

public class WelcomeController {

    @FXML
    private void gotoLogin() throws IOException {
        App.setRoot("CreateAccount"); // *** change to a different screen later; set to CreateAccount temporarily ***
    }

    @FXML
    private void gotoCreateAccount() throws IOException {
        App.setRoot("CreateAccount");
    }
}