
package com.controllers;

import java.io.IOException;

import com.hurricane.App;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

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

    @FXML
    private void increaseBeds() {
        if (bedsInUse < shelter.capacity) {
            bedsInUse++;
            updateDisplay();
        }
    }

    @FXML
    private void decreaseBeds() {
        if (bedsInUse > 0) {
            bedsInUse--;
            updateDisplay();
        }
    }

    @FXML
    private void increaseWater() {
        water++;
        updateDisplay();
    }

    @FXML
    private void decreaseWater() {
        if (water > 0) water--;
        updateDisplay();
    }

    @FXML
    private void increaseFirstAid() {
        firstAid++;
        updateDisplay();
    }

    @FXML
    private void decreaseFirstAid() {
        if (firstAid > 0) firstAid--;
        updateDisplay();
    }

    @FXML
    private void increaseBlankets() {
        blankets++;
        updateDisplay();
    }

    @FXML
    private void decreaseBlankets() {
        if (blankets > 0) blankets--;
        updateDisplay();
    }

    @FXML
    private void selectOpen() {
        status = "Open";
        updateDisplay();
    }

    @FXML
    private void selectFull() {
        status = "Full";
        updateDisplay();
    }

    @FXML
    private void selectClosed() {
        status = "Closed";
        updateDisplay();
    }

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

    @FXML
    private void goBack() {
        try {
            App.setRoot("BrowseShelters");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
