package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class WelcomeController {

    @FXML
    private TextField txt_password;

    @FXML
    private TextField txt_user_name;

    @FXML
    void createAccount(ActionEvent event) throws IOException {
        App.setRoot("CreateAccount");
    }

    // Currently sets default home screen to VolunteerHome for now
    // (logging in with an existing user automatically sets the home screen to VolunteerHome) 
    @FXML
    void login(ActionEvent event) throws IOException {
        String username = txt_user_name.getText();
        String password = txt_password.getText();

        EmergencyReliefApplication app = EmergencyReliefApplication.getInstance();
        if(app.login(username, password)) {
           App.setRoot("VolunteerHome");

           /* need to fix the commented section below to go to the correct home screen based on the role of the user
            * when logging in with an existing user, it doesn't work because the role (victim or volunteer) is not assigned

           /*  App.role = app.getCurrentUser().getRole();
            if (App.role.equals("VOLUNTEER")) {
                App.setRoot("VolunteerHome");
            } else {
                App.setRoot("VictimHome");
            }*/
        }
    }

}
