package com.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;

public class CreateReliefRequestController {

    @FXML private ToggleButton lowSeverityButton;
    @FXML private ToggleButton mediumSeverityButton;
    @FXML private ToggleButton highSeverityButton;

    @FXML private ToggleButton lowUrgencyButton;
    @FXML private ToggleButton mediumUrgencyButton;
    @FXML private ToggleButton highUrgencyButton;

    @FXML private Label peopleCountLabel;
    @FXML private TextArea descriptionArea;
    @FXML private TextField locationField;
    @FXML private MenuButton assistanceTypeMenu;

    private String selectedAssistanceType = "";
    private String confirmedAddress = "";
    private int peopleCount = 3;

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

        // Severity toggle group
        lowSeverityButton.setToggleGroup(severityGroup);
        mediumSeverityButton.setToggleGroup(severityGroup);
        highSeverityButton.setToggleGroup(severityGroup);

        // Urgency toggle group
        lowUrgencyButton.setToggleGroup(urgencyGroup);
        mediumUrgencyButton.setToggleGroup(urgencyGroup);
        highUrgencyButton.setToggleGroup(urgencyGroup);

        // Default selections
        mediumSeverityButton.setSelected(true);
        highUrgencyButton.setSelected(true);

        // Update toggle styles when selections change
        severityGroup.selectedToggleProperty().addListener(
            (observable, oldValue, newValue) -> updateSeverityStyles()
        );

        urgencyGroup.selectedToggleProperty().addListener(
            (observable, oldValue, newValue) -> updateUrgencyStyles()
        );

        updateSeverityStyles();
        updateUrgencyStyles();

        updatePeopleCount();
    }

    // Severity styling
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

    // Urgency styling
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

    // Increase number of people
    @FXML
    private void increasePeople() {
        peopleCount++;
        updatePeopleCount();
    }

    // Decrease number of people
    @FXML
    private void decreasePeople() {
        if (peopleCount > 1) {
            peopleCount--;
            updatePeopleCount();
        }
    }

    // Update the displayed number
    private void updatePeopleCount() {
        peopleCountLabel.setText(String.valueOf(peopleCount));
    }

    public int getPeopleCount() {
        return peopleCount;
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
        String enteredAddress = locationField.getText().trim();

        if (enteredAddress.isEmpty()) {
            System.out.println("Please enter an address.");
            return;
        }

        confirmedAddress = enteredAddress;

        System.out.println("Address confirmed: " + confirmedAddress);
    }

    @FXML
    private void selectAssistanceType(javafx.event.ActionEvent event) {
        MenuItem selectedItem = (MenuItem) event.getSource();

        selectedAssistanceType = selectedItem.getText();

        assistanceTypeMenu.setText(selectedAssistanceType);

        assistanceTypeMenu.setStyle(
            "-fx-border-color: #1E4D7B;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-background-color: white;" +
            "-fx-font-size: 15;" +
            "-fx-alignment: CENTER_LEFT;" +
            "-fx-padding: 0 15 0 15;" +
            "-fx-text-fill: #333333;"
        );
    }

    public String getAssistanceType() {
        return selectedAssistanceType;
    }

    public String getAddress() {
        return confirmedAddress;
    }

    @FXML
    private void createAccount() {
        System.out.println("Submit request clicked");
        System.out.println("Severity: " + getSeverity());
        System.out.println("Urgency: " + getUrgency());
        System.out.println("People needing help: " + getPeopleCount());
        System.out.println("Description: " + descriptionArea.getText());
        System.out.println("Assistance Type: " + getAssistanceType());
    }
}
