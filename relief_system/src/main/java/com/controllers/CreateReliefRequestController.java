package com.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.Location;
import com.model.Pet;
import com.model.ReliefRequest;
import com.model.RequestStatus;
import com.model.RequestType;
import com.model.SeverityLevel;
import com.model.UrgencyLevel;

import javafx.scene.control.Alert;


public class CreateReliefRequestController {

    private EmergencyReliefApplication app;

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

        app = EmergencyReliefApplication.getInstance();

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
private void submitRequest() {
    if (selectedAssistanceType.isBlank()) {
        showError("Please select the type of assistance you need.");
        return;
    }

    String address = locationField.getText().trim();

    if (address.isBlank()) {
        showError("Please enter your location.");
        return;
    }

    if (descriptionArea.getText().trim().isBlank()) {
        showError("Please describe what is happening.");
        return;
    }

    RequestType type;

    switch (selectedAssistanceType) {
        case "Medical":
            type = RequestType.MEDICAL;
            break;
        case "Fire Protection":
            type = RequestType.FIRE_PROTECTION;
            break;
        case "EMS":
            type = RequestType.EMS;
            break;
        default:
            showError("Please choose a valid assistance type.");
            return;
    }

    SeverityLevel severity = getSeverity().equals("Low")
            ? SeverityLevel.LOW
            : getSeverity().equals("Medium")
            ? SeverityLevel.HIGH
            : SeverityLevel.CRITICAL;

    UrgencyLevel urgency = getUrgency().equals("Low")
            ? UrgencyLevel.LOW
            : getUrgency().equals("Medium")
            ? UrgencyLevel.HIGH
            : UrgencyLevel.CRITICAL;

    Location location = new Location(address, "", "", "");

    ReliefRequest request = new ReliefRequest(
            UUID.randomUUID(),
            RequestStatus.RECEIVED,
            type,
            severity,
            urgency,
            descriptionArea.getText().trim(),
            peopleCount,
            new ArrayList<Pet>(),
            location,
            ""
    );

    app.submitRequest(request);

    Alert success = new Alert(Alert.AlertType.INFORMATION);
    success.setTitle("Request Submitted");
    success.setHeaderText(null);
    success.setContentText("Your relief request was submitted successfully.");
    success.showAndWait();

    try {
        App.setRoot("VictimHome");
    } catch (IOException e) {
        showError("The request was saved, but the home screen could not be opened.");
    }
}

private void showError(String message) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Missing Information");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
}

}
