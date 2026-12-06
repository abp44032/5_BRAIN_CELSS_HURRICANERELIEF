
package com.controllers;

import java.io.IOException;

import com.hurricane.App;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/**
 * Controller for managing and displaying the capacity and resources of a selected shelter.
 * It provides functionality to adjust the number of beds in use, water, first aid kits,
 * blankets, and the shelter's status (Open, Full, Closed).
 * FOR VOLUNTEERS
 */
public class ShelterCapacityController {

    @FXML private Label shelterNameLabel;
    @FXML private Label bedsLabel;
    @FXML private Label waterLabel;
    @FXML private Label firstAidLabel;
    @FXML private Label blanketsLabel;
    @FXML private Label bedProgressLabel;

    @FXML private Button openButton;
    @FXML private Button fullButton;
    @FXML private Button closedButton;

    private BrowseSheltersController.Shelter shelter;

    private int bedsInUse;
    private int water;
    private int firstAid;
    private int blankets;
    private String status;

    /**
     * Initializes the controller by loading the selected shelter's data and updating the display.
     * If no shelter is selected, it displays a message indicating that.
     */
    @FXML
    public void initialize() {
        shelter = BrowseSheltersController.selectedShelter;

        if (shelter == null) {
            shelterNameLabel.setText("No shelter selected");
            return;
        }

        shelterNameLabel.setText(shelter.name);

        bedsInUse = shelter.capacity - shelter.available;
        water = shelter.water;
        firstAid = shelter.firstAidKits;
        blankets = shelter.blankets;
        status = shelter.status;

        updateDisplay();
    }

    /**
     * Increases the number of beds in use by one, if it does not exceed the shelter's capacity.
     */
    @FXML
    private void increaseBeds() {
        if (bedsInUse < shelter.capacity) {
            bedsInUse++;
            updateDisplay();
        }
    }

    /**
     * Decreases the number of beds in use by one, if it is greater than zero.
     */
    @FXML
    private void decreaseBeds() {
        if (bedsInUse > 0) {
            bedsInUse--;
            updateDisplay();
        }
    }

    /**
     * Increases the number of water units by one.
     */
    @FXML
    private void increaseWater() {
        water++;
        updateDisplay();
    }

    /**
     * Decreases the number of water units by one, if it is greater than zero.
     */
    @FXML
    private void decreaseWater() {
        if (water > 0) water--;
        updateDisplay();
    }

    /**
     * Increases the number of first aid kits by one.
     */
    @FXML
    private void increaseFirstAid() {
        firstAid++;
        updateDisplay();
    }

    /**
     * Decreases the number of first aid kits by one, if it is greater than zero.
     */
    @FXML
    private void decreaseFirstAid() {
        if (firstAid > 0) firstAid--;
        updateDisplay();
    }

    /**
     * Increases the number of blankets by one.
     */
    @FXML
    private void increaseBlankets() {
        blankets++;
        updateDisplay();
    }

    /**
     * Decreases the number of blankets by one, if it is greater than zero.
     */
    @FXML
    private void decreaseBlankets() {
        if (blankets > 0) blankets--;
        updateDisplay();
    }

    /**
     * Sets the shelter's status to "Open" and updates the display.
     */
    @FXML
    private void selectOpen() {
        status = "Open";
        updateDisplay();
    }

    /**
     * Sets the shelter's status to "Full" and updates the display.
     */
    @FXML
    private void selectFull() {
        status = "Full";
        updateDisplay();
    }

    /**
     * Sets the shelter's status to "Closed" and updates the display.
     */
    @FXML
    private void selectClosed() {
        status = "Closed";
        updateDisplay();
    }

    /**
     * Updates the display labels and buttons based on the current shelter data.
     * It shows the number of beds in use, available resources, and the selected status.
     */
    @FXML
    private void updateDisplay() {
        bedsLabel.setText(bedsInUse + " of " + shelter.capacity);
        bedProgressLabel.setText("Beds in use");

        waterLabel.setText(String.valueOf(water));
        firstAidLabel.setText(String.valueOf(firstAid));
        blanketsLabel.setText(String.valueOf(blankets));

        double progress = (double) bedsInUse / shelter.capacity;
        // The FXML progress bar is updated separately if added.

        updateStatusButtons();
    }

    /**
     * Updates the styles of the status buttons based on the currently selected status.
     * The selected status button is highlighted, while the others are displayed in their normal state.
     */
    private void updateStatusButtons() {
        String selectedStyle =
            "-fx-background-color: #1E3D63;" +
            "-fx-background-radius: 20;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 16;" +
            "-fx-font-weight: bold;";

        String normalStyle =
            "-fx-background-color: white;" +
            "-fx-background-radius: 20;" +
            "-fx-border-color: #AAB5C0;" +
            "-fx-border-radius: 20;" +
            "-fx-text-fill: #0A2540;" +
            "-fx-font-size: 16;" +
            "-fx-font-weight: bold;";

        openButton.setStyle(status.equals("Open")
            ? selectedStyle : normalStyle);

        fullButton.setStyle(status.equals("Full")
            ? selectedStyle : normalStyle);

        closedButton.setStyle(status.equals("Closed")
            ? selectedStyle : normalStyle);
    }

    /**
     * Saves the changes made to the shelter's capacity and resources.
     * It updates the shelter's available beds, water, first aid kits, blankets, and status.
     * After saving, it navigates back to the Browse Shelters screen.
     */
    @FXML
    private void saveChanges() {
        if (shelter == null) return;

        shelter.available = shelter.capacity - bedsInUse;
        shelter.water = water;
        shelter.firstAidKits = firstAid;
        shelter.blankets = blankets;
        shelter.status = status;
        shelter.currentlyOpen = status.equals("Open");

        try {
            App.setRoot("BrowseShelters");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Navigates the user back to the Browse Shelters screen without saving changes.
     * @throws IOException if navigation fails
     */
    @FXML
    private void goBack() throws IOException {
        App.setRoot("BrowseShelters"); 
    }
}
