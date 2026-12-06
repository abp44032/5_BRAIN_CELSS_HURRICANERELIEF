package com.controllers;

import java.io.IOException;

import com.hurricane.App;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

/**
 * Controller for displaying detailed information about a selected shelter.
 * It shows the shelter's name, capacity, status, and available resources such as water,
 * first aid kits, and blankets. It also provides a visual representation of the proportion
 * of beds in use at the shelter.
 * FOR VICTIMS
 */
public class ShelterInfoController {

    @FXML private Label shelterNameLabel;
    @FXML private Label bedsLabel;
    @FXML private Label statusLabel;
    @FXML private Label waterLabel;
    @FXML private Label firstAidLabel;
    @FXML private Label blanketsLabel;

    /**
     * Progress bar to visually represent the proportion of beds in use at the shelter.
     */
    @FXML private ProgressBar bedProgressBar;

    private BrowseSheltersController.Shelter shelter;

    /**
     * Initializes the controller by loading the selected shelter's data and updating the display.
     * If no shelter is selected, it displays a message indicating that.
     */
    @FXML
    public void initialize() {

        shelter = BrowseSheltersController.selectedShelter;

        if (shelter == null) {
            shelterNameLabel.setText("No shelter selected");
            bedsLabel.setText("Information unavailable");
            statusLabel.setText("Unavailable");
            waterLabel.setText("—");
            firstAidLabel.setText("—");
            blanketsLabel.setText("—");
            bedProgressBar.setProgress(0);
            return;
        }

        shelterNameLabel.setText(shelter.name);

        int bedsInUse = shelter.capacity - shelter.available;

        bedsLabel.setText(
            bedsInUse + " of " + shelter.capacity + " beds in use"
        );

        double progress = shelter.capacity > 0
            ? (double) bedsInUse / shelter.capacity
            : 0;

        bedProgressBar.setProgress(progress);

        statusLabel.setText(shelter.status);

        waterLabel.setText(
            String.valueOf(shelter.water)
        );

        firstAidLabel.setText(
            String.valueOf(shelter.firstAidKits)
        );

        blanketsLabel.setText(
            String.valueOf(shelter.blankets)
        );
    }

    /**
     * Navigates the user back to the Browse Shelters screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void goBack() {
        try {
            App.setRoot("BrowseShelters");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

