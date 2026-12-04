package com.controllers;

import java.io.IOException;
import com.hurricane.App;
import javafx.fxml.FXML;

public class VolunteerProfileController {

    @FXML
    private void handleLogout() throws IOException {
        App.setRoot("Welcome");
    }
}
