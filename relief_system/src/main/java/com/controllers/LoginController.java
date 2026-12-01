
package com.controllers;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;

public class LoginController {

    @FXML
    private Button btn_login;

    @FXML
    private TextField txt_password;

    @FXML
    private TextField txt_username;

    @FXML
    void back(ActionEvent event) throws IOException {
        App.setRoot("home");
    }

    @FXML
<<<<<<< HEAD
    void login(ActionEvent event) {
        String username = txt_username.getText();
        String password = txt_password.getText();

        System.out.println("Your name is: " + username);
=======
    void login (ActionEvent event) throws IOException {
        String username = txt_username.getText();
        String password = txt_password.getText();
        System.out.println("Your name is: " + username + " and your password is: " + password);

        EmergencyReliefApplication app = new EmergencyReliefApplication();
        if(app.login(username, password)) {
            App.role = app.getCurrentUser().getRole();
            if (App.role.equals("VOLUNTEER")) {
                App.setRoot("VolunteerHome");
            } else {
                App.setRoot("VictimHome");
            }
        }
>>>>>>> 417aa129e56e395fce5e169efa2f12d0712bb2a1
    }
}
