package com.controllers;

import java.io.IOException;

import javafx.fxml.FXML;
import com.hurricane.App;

public class SplashController {

    @FXML
    private void openLogin() throws IOException {
        App.setRoot("login");
    }
}