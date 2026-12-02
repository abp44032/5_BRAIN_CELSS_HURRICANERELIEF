package com.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;

public class CreateReliefRequestController {

    @FXML private ToggleButton lowSeverityButton;
    @FXML private ToggleButton mediumSeverityButton;
    @FXML private ToggleButton highSeverityButton;

    @FXML private ToggleButton lowUrgencyButton;
    @FXML private ToggleButton mediumUrgencyButton;
    @FXML private ToggleButton highUrgencyButton;

    private final ToggleGroup severityGroup = new ToggleGroup();
    private final ToggleGroup urgencyGroup = new ToggleGroup();

    private final String unselectedStyle =
        "-fx-background-color: white;" +
        "-fx-text-fill: #1E4D7B;" +
        "-fx-border-color: #1E4D7B;" +
        "-fx-border-width: 1.5;" +
        "-fx-border-radius: 22;" +
        "-fx-background-radius: 22;" +
        "-fx-font-size: 16px;";

    private final String selectedStyle =
        "-fx-background-color: #173E70;" +
        "-fx-text-fill: white;" +
        "-fx-border-color: #173E70;" +
        "-fx-border-width: 1.5;" +
        "-fx-border-radius: 22;" +
        "-fx-background-radius: 22;" +
        "-fx-font-size: 16px;";

    @FXML
    public void initialize() {
        lowSeverityButton.setToggleGroup(severityGroup);
        mediumSeverityButton.setToggleGroup(severityGroup);
        highSeverityButton.setToggleGroup(severityGroup);

        lowUrgencyButton.setToggleGroup(urgencyGroup);
        mediumUrgencyButton.setToggleGroup(urgencyGroup);
        highUrgencyButton.setToggleGroup(urgencyGroup);

        mediumSeverityButton.setSelected(true);
        highUrgencyButton.setSelected(true);

        severityGroup.selectedToggleProperty().addListener(
            (observable, oldValue, newValue) -> updateSeverityStyles()
        );

        urgencyGroup.selectedToggleProperty().addListener(
            (observable, oldValue, newValue) -> updateUrgencyStyles()
        );

        updateSeverityStyles();
        updateUrgencyStyles();
    }

    private void updateSeverityStyles() {
        lowSeverityButton.setStyle(
            lowSeverityButton.isSelected() ? selectedStyle : unselectedStyle
        );
        mediumSeverityButton.setStyle(
            mediumSeverityButton.isSelected() ? selectedStyle : unselectedStyle
        );
        highSeverityButton.setStyle(
            highSeverityButton.isSelected() ? selectedStyle : unselectedStyle
        );
    }

    private void updateUrgencyStyles() {
        lowUrgencyButton.setStyle(
            lowUrgencyButton.isSelected() ? selectedStyle : unselectedStyle
        );
        mediumUrgencyButton.setStyle(
            mediumUrgencyButton.isSelected() ? selectedStyle : unselectedStyle
        );
        highUrgencyButton.setStyle(
            highUrgencyButton.isSelected() ? selectedStyle : unselectedStyle
        );
    }

    public String getSeverity() {
        ToggleButton selected =
            (ToggleButton) severityGroup.getSelectedToggle();

        return selected == null ? "" : selected.getText();
    }

    public String getUrgency() {
        ToggleButton selected =
            (ToggleButton) urgencyGroup.getSelectedToggle();

        return selected == null ? "" : selected.getText();
    }

    @FXML
    private void ChangeAddress() {
        System.out.println("Change address clicked");
    }

    @FXML
    private void createAccount() {
        System.out.println("Submit request clicked");
        System.out.println("Severity: " + getSeverity());
        System.out.println("Urgency: " + getUrgency());
    }
}
