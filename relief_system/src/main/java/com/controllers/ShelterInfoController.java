package com.controllers;

import java.io.IOException;

import com.hurricane.App;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class ShelterInfoController {

    @FXML private Label shelterNameLabel;
    @FXML private Label bedsLabel;
    @FXML private Label statusLabel;
    @FXML private Label waterLabel;
    @FXML private Label firstAidLabel;
    @FXML private Label blanketsLabel;

    @FXML private ProgressBar bedProgressBar;

    private BrowseSheltersController.Shelter shelter;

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

    @FXML
    private void goBack() {
        try {
            App.setRoot("BrowseShelters");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

