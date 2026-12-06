package com.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;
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

/**
 * Handles request details, assistance selection, severity,
 * urgency, location, and submission of relief requests.
 */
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
    @FXML private Button personDetailsButton;
    @FXML private Button petDetailsButton;

    private String selectedAssistanceType = "";
    private String confirmedAddress = "";
    private int peopleCount = 3;
    private String personDetails = "";
    private String petDetails = "";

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

    /**
     * Initializes the relief request form.
     * Sets up toggle groups, default selections, selection listeners,
     * button styling, and the initial people count.
     */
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

    /**
     * Updates the appearance of the severity buttons based on
     * which severity option is currently selected.
     */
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

    /**
     * Updates the appearance of the urgency buttons based on
     * which urgency option is currently selected.
     */    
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

    /**
     * Increases the number of people requiring assistance
     * and refreshes the displayed count.
     */
    @FXML
    private void increasePeople() {
        peopleCount++;
        updatePeopleCount();
    }
    /**
     * Decreases the number of people requiring assistance.
     * Prevents the count from dropping below one.
     */
    @FXML
    private void decreasePeople() {
        if (peopleCount > 1) {
            peopleCount--;
            updatePeopleCount();
        }
    }

    /**
     * Updates the people count label to display the current count.
    */
    private void updatePeopleCount() {
        peopleCountLabel.setText(String.valueOf(peopleCount));
    }

    public int getPeopleCount() {
        return peopleCount;
    }

    /**
     * Returns the text of the currently selected severity option.
     * If no option is selected, returns an empty string.
     * @return the selected severity, or an empty string if none is selected
    */
    public String getSeverity() {
        ToggleButton selected =
            (ToggleButton) severityGroup.getSelectedToggle();

        return selected == null ? "" : selected.getText();
    }

    /**
     * Returns the text of the currently selected urgency option.
     *
     * @return the selected urgency, or an empty string if none is selected
     */
    public String getUrgency() {
        ToggleButton selected =
            (ToggleButton) urgencyGroup.getSelectedToggle();

        return selected == null ? "" : selected.getText();
    }

    /**
     * Confirms the address entered in the location field.
     * Displays a message if the address field is empty.
     */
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

    /**
     * Updates the selected assistance type using the chosen menu item.
     * Also updates the menu button text and appearance.
     *
     * @param event the action event generated by selecting a menu item
     */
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

    /**
     * Opens a popup where the user can enter or edit additional
     * information about the people requiring assistance.
     */
    @FXML 
    private void openPersonDetails() {
        personDetails = showDetailsPopup(
            "Person Details",
            "List each person's name and any details (optional).",
            personDetails
        );
        personDetailsButton.setText(personDetails.isEmpty() ? "Add person details" : "Edit person details");
    }

    /**
     * Opens a popup where the user can enter or edit information
     * about pets included in the relief request.
     */
    @FXML 
    private void openPetDetails() {
        petDetails = showDetailsPopup(
            "Pet Details",
            "List each pet's name, type (dog, cat, etc.), and any details (optional).",
            petDetails
        );
        petDetailsButton.setText(petDetails.isEmpty() ? "Add pet details" : "Edit pet details");
    }

    /**
     * Helper method to show a popup text box so the user can enter person or pet details
     * @param title title of popup window
     * @param header instructions shown at the top of the popup
     * @param currentText the text already entered. shown when the popup opens
     * @return text that user types in when "OK" is clicked; returns old text if cancelled
     */
    private String showDetailsPopup(String title, String header, String currentText) {
        TextArea textArea = new TextArea(currentText);
        textArea.setWrapText(true);
        textArea.setPrefRowCount(6);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.initOwner(personDetailsButton.getScene().getWindow());
        dialog.setTitle(title);
        dialog.setHeaderText(header);
        dialog.getDialogPane().setContent(textArea);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        Optional<ButtonType> result = dialog.showAndWait();
        if(result.isPresent() && result.get() == ButtonType.OK) {
            return textArea.getText().trim();
        }
        return currentText;
    }

    /**
     * Returns the assistance category selected by the user
     * @return the selected assistance type
     */
    public String getAssistanceType() {
        return selectedAssistanceType;
    }

    /**
     * Returns the confirmed address entered by the user.
     * @return the confirmed request address
     */
    public String getAddress() {
        return confirmedAddress;
    }

    /**
     * Validates the relief request information and creates a new request.
     * Checks the assistance type, location, and description before
     * saving the request and navigating back to the victim home screen.
     */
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

        String fullDescription = descriptionArea.getText().trim();
        if (!personDetails.isEmpty()) {
            fullDescription += "\n\nPeople: " + personDetails;
        }
        if (!petDetails.isEmpty()) {
            fullDescription += "\n\nPets: " + petDetails;
        }

        ReliefRequest request = new ReliefRequest(
                UUID.randomUUID(),
                RequestStatus.RECEIVED,
                type,
                severity,
                urgency,
                fullDescription,
                peopleCount,
                new ArrayList<Pet>(),
                location,
                ""
        );

        if (!app.submitRequest(request)) {
            showError("Your request could not be saved. Please make sure you are logged in and try again.");
            return;
        }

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

    /**
     * Displays an error alert with the provided message.
     *
     * @param message the error message to display to the user
     */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Missing Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
