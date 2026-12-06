package com.controllers;

import java.io.IOException;

import com.hurricane.App;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Controller for the navigation bar. Handles navigation between different
 * screens based on the user's role (volunteer or victim).
 */
public class NavBarController {

    @FXML private ImageView homeIcon;
    @FXML private ImageView plusIcon;
    @FXML private ImageView listIcon;
    @FXML private ImageView locationIcon;
    @FXML private ImageView profileIcon;

    // Remember which navigation tab is selected
    private String activeTab = "home";

    /**
     * Initializes the navigation bar by determining the active tab based on
     * the current page and updating the icons accordingly.
     */
    @FXML
    private void initialize() {
        activeTab = getActiveTabForPage(App.currentPage);
        updateIcons();
    }

    /**
     * Determines if the current user is a volunteer based on their role.
     * @return true if the user is a volunteer, false otherwise
     */
    private boolean isVolunteer() {
        return "VOLUNTEER".equals(App.role);
    }

    /**
     * Updates the icons in the navigation bar based on the active tab.
     * The active tab's icon is displayed in its "active" state, while
     * other icons are displayed in their "inactive" state.
     */
    private void updateIcons() {

        // Set the icons based on the active tab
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

    /**
     * Sets the icon for a given ImageView based on whether it is the active tab.
     * @param icon the ImageView to set the icon for
     * @param inactiveImage the filename of the inactive image
     * @param activeImage the filename of the active image
     * @param tab the name of the tab associated with this icon
     */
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

    /**
     * Determines the active tab based on the current page.
     * @param page the name of the current page
     * @return the name of the active tab
     */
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
    /**
     * Navigates the user to the home screen based on their role.
     * @throws IOException if navigation fails
     */
    @FXML
    private void gotoHome() throws IOException {
        activeTab = "home";
        App.setRoot(isVolunteer() ? "VolunteerHome" : "VictimHome");
    }

    /**
     * Navigates the user to the create request or accepted requests screen
     * based on their role.
     * @throws IOException if navigation fails
     */
    @FXML
    private void gotoCreateRequest() throws IOException {
        activeTab = "plus";
        // volunteers see accepted requests; victims create a new request
        App.setRoot(isVolunteer() ? "VolunteerAcceptedRequest" : "CreateReliefRequest");
    }

    /**
     * Navigates the user to the view requests or browse requests screen
     * based on their role.
     * @throws IOException if navigation fails
     */
    @FXML
    private void gotoViewRequests() throws IOException {
        activeTab = "list";
        App.setRoot(isVolunteer() ? "BrowseReliefRequest" : "ViewReliefRequest");
    }

    /**
     * Navigates the user to the browse shelters screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void gotoBrowseShelters() throws IOException {
        activeTab = "location";
        App.setRoot("BrowseShelters");
    }

    /**
     * Navigates the user to their profile screen based on their role.
     * @throws IOException if navigation fails
     */
    @FXML
    private void gotoProfile() throws IOException {
        activeTab = "profile";
        App.setRoot(isVolunteer() ? "VolunteerProfile" : "VictimProfile");
    }
}
