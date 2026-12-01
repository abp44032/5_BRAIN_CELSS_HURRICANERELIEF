package com.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import com.hurricane.App;

public class CreateAccountController {

    @FXML
    private void pickVictim() {
        App.role = "RESIDENT";
    }

    @FXML
    private void pickVolunteer() {
        App.role = "VOLUNTEER";
    }

    @FXML
    private void createAccount() throws IOException {
        if ("VOLUNTEER".equals(App.role)) {
            App.setRoot("VolunteerHome");
        } else {
            App.setRoot("VictimHome");
        }
    }
}