package com.controllers;

import java.io.IOException;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class WelcomeController {

    @FXML
    private TextField txt_password;

    @FXML
    private TextField txt_user_name;

    @FXML 
    private Label lbl_error;

    @FXML
    void createAccount(ActionEvent event) throws IOException {
        App.setRoot("CreateAccount");
    }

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
