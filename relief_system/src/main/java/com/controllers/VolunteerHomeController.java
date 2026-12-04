package com.controllers;

import java.io.IOException;
import com.hurricane.App;
import javafx.fxml.FXML;

public class VolunteerHomeController {
    @FXML
    private void viewMoreRequests() throws IOException {
        App.setRoot("BrowseReliefRequest");
    }
}
