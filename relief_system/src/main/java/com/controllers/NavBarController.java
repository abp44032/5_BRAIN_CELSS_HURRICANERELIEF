package com.controllers;

import java.io.IOException;

import com.hurricane.App;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class NavBarController {

    @FXML private ImageView homeIcon;
    @FXML private ImageView plusIcon;
    @FXML private ImageView listIcon;
    @FXML private ImageView locationIcon;
    @FXML private ImageView profileIcon;

    // Remember which navigation tab is selected
    private String activeTab = "home";

    @FXML
    private void initialize() {
        activeTab = getActiveTabForPage(App.currentPage);
        updateIcons();
    }

    private boolean isVolunteer() {
        return "VOLUNTEER".equals(App.role);
    }

    private void updateIcons() {

        setIcon(homeIcon, "Home.png", "activeHome.png",
                "home");

        setIcon(plusIcon, "Plus.png", "activePlus.png",
                "plus");

        setIcon(listIcon, "List.png", "activeList.png",
                "list");

        setIcon(locationIcon, "location_on.png",
                "activeLocation Icon.png", "location");

        setIcon(profileIcon, "person.png", "activeperson.png",
                "profile");
    }

    private void setIcon(ImageView icon, String inactiveImage,
                         String activeImage, String tab) {

        String imageName = activeTab.equals(tab)
                ? activeImage
                : inactiveImage;

        String imagePath = "/com/hurricane/images/" + imageName;

        icon.setImage(new Image(
                getClass().getResource(imagePath).toExternalForm()
        ));
    }

    public static String getActiveTabForPage(String page) {
        switch (page) {
            case "VolunteerHome":
            case "VictimHome":
                return "home";

            case "CreateReliefRequest":
            case "VolunteerAcceptedRequest":
                return "plus";

            case "BrowseReliefRequest":
            case "ViewReliefRequest":
                return "list";

            case "BrowseShelters":
                return "location";

            case "VolunteerProfile":
            case "VictimProfile":
                return "profile";

            default:
                return "";
        }
    }
    @FXML
    private void gotoHome() throws IOException {
        activeTab = "home";
        App.setRoot(isVolunteer() ? "VolunteerHome" : "VictimHome");
    }

    @FXML
    private void gotoCreateRequest() throws IOException {
        activeTab = "plus";
        // volunteers see accepted requests; victims create a new request
        App.setRoot(isVolunteer() ? "VolunteerAcceptedRequest" : "CreateReliefRequest");
    }

    @FXML
    private void gotoViewRequests() throws IOException {
        activeTab = "list";
        App.setRoot(isVolunteer() ? "BrowseReliefRequest" : "ViewReliefRequest");
    }

    @FXML
    private void gotoBrowseShelters() throws IOException {
        activeTab = "location";
        App.setRoot("BrowseShelters");
    }

    @FXML
    private void gotoProfile() throws IOException {
        activeTab = "profile";
        App.setRoot(isVolunteer() ? "VolunteerProfile" : "VictimProfile");
    }
}
