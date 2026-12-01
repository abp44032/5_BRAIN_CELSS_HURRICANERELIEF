package com.controllers;

import java.io.IOException;
import com.hurricane.App;
import javafx.fxml.FXML;

public class NavBarController {
    private boolean isVolunteer() {
        return "VOLUNTEER".equals(App.role);
    }

    @FXML private void gotoHome() throws IOException {
        App.setRoot(isVolunteer() ? "VolunteerHome" : "VictimHome");
    }

    @FXML private void gotoCreateRequest() throws IOException {
        App.setRoot("CreateReliefRequest");
    }

    @FXML private void gotoViewRequests() throws IOException {
        App.setRoot(isVolunteer() ? "BrowseReliefRequest" : "ViewReliefRequest");
    }

    @FXML private void gotoBrowseShelters() throws IOException {
        App.setRoot("BrowseShelters");
    }

    @FXML private void gotoProfile() throws IOException {
        App.setRoot(isVolunteer() ? "VolunteerProfile" : "VictimProfile");
    }
}
