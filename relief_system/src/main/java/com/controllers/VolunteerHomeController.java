package com.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.hurricane.App;
import com.model.EmergencyReliefApplication;
import com.model.ReliefRequest;
import com.model.ReliefRequestList;
import com.model.RequestStatus;
import com.model.User;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

/**
 * Controller for the Volunteer Home screen.
 * It displays open relief requests and provides functionality for
 * volunteers to accept requests, view details, and contact victims.
 */
public class VolunteerHomeController {

    private EmergencyReliefApplication app;
    private ArrayList<ReliefRequest> openRequests;
    
    @FXML private Group card1;
    @FXML private Label card1TypeLabel;
    @FXML private Label card1ColonLabel;
    @FXML private Label card1SeverityLabel;
    @FXML private Label card1NameLabel;
    @FXML private Label card1AddressLabel;
    @FXML private Label card1PeopleLabel;
    @FXML private Label card1PetsLabel;

    @FXML private Group card2;
    @FXML private Label card2TypeLabel;
    @FXML private Label card2ColonLabel;
    @FXML private Label card2SeverityLabel;
    @FXML private Label card2NameLabel;
    @FXML private Label card2AddressLabel;
    @FXML private Label card2PeopleLabel;
    @FXML private Label card2PetsLabel;

    @FXML private Group card3;
    @FXML private Label card3TypeLabel;
    @FXML private Label card3ColonLabel;
    @FXML private Label card3SeverityLabel;
    @FXML private Label card3NameLabel;
    @FXML private Label card3AddressLabel;
    @FXML private Label card3PeopleLabel;
    @FXML private Label card3PetsLabel;

    @FXML private Label noRequestsLabel;

    /**
     * Initializes the controller by loading open relief requests
     * and updating the display with the first three requests.
     * If there are no open requests, it shows a message indicating that.
     */
    @FXML
    public void initialize() {
        app = EmergencyReliefApplication.getInstance();
        openRequests = app.getOpenRequests();

        fillCard(0, card1, card1TypeLabel, card1ColonLabel, card1SeverityLabel,
                card1NameLabel, card1AddressLabel, card1PeopleLabel, card1PetsLabel);
        fillCard(1, card2, card2TypeLabel, card2ColonLabel, card2SeverityLabel,
                card2NameLabel, card2AddressLabel, card2PeopleLabel, card2PetsLabel);
        fillCard(2, card3, card3TypeLabel, card3ColonLabel, card3SeverityLabel,
                card3NameLabel, card3AddressLabel, card3PeopleLabel, card3PetsLabel);
        noRequestsLabel.setVisible(openRequests.isEmpty());
    }

    /**
     * Fills the specified card with the details of the relief request at the given index.
     * If there are fewer requests than cards, the remaining cards will be hidden.
     * @param index the index of the relief request to display
     * @param card the Group representing the card to fill
     * @param type the Label for the request type
     * @param colon the Label for the colon separator
     * @param severity the Label for the request severity
     * @param name the Label for the requester name
     * @param address the Label for the request location
     * @param people the Label for the number of people affected
     * @param pets the Label for pet information
     */
    private void fillCard(int index, Group card, Label type, Label colon, Label severity,
            Label name, Label address, Label people, Label pets) {
        if (index >= openRequests.size()) {
            card.setVisible(false);
            return;
        }

        ReliefRequest request = openRequests.get(index);
        card.setVisible(true);
        type.setText(ReliefRequest.formatEnum(request.getType().toString()));
        severity.setText(ReliefRequest.formatEnum(request.getSeverity().toString()));
        colon.layoutXProperty().bind(type.layoutXProperty().add(type.widthProperty()).add(4));
        severity.layoutXProperty().bind(colon.layoutXProperty().add(colon.widthProperty()).add(6));
        name.setText(app.getRequesterName(request));
        address.setText(request.getLocationText());
        people.setText(request.getPeopleCountText());
        pets.setText("· " + request.getPetsText());
    }

    /**
     * Opens the details screen for the relief request displayed
     * in the corresponding home screen card.
     *
     * @throws IOException if navigation fails
     */
    @FXML 
    private void openCard1() throws IOException {
        openRequest(0);
    }

    /**
     * Opens the details screen for the relief request displayed
     * in the corresponding home screen card.
     *
     * @throws IOException if navigation fails
     */
    @FXML
    private void openCard2() throws IOException {
        openRequest(1);
    }

    /**
     * Opens the details screen for the relief request displayed
     * in the corresponding home screen card.
     *
     * @throws IOException if navigation fails
     */
    @FXML
    private void openCard3() throws IOException {
        openRequest(2);
    }

    /**
     * Navigates to the screen displaying all available relief requests.
     *
     * @throws IOException if navigation fails
     */
    private void openRequest(int index) throws IOException {
        if (index >= openRequests.size()) {
            return;
        }
        app.setSelectedRequest(openRequests.get(index));
        VolunteerRequestDetailsController.backScreen = "VolunteerHome";
        App.setRoot("VolunteerRequestDetails");
    }

    /**
     * Navigates the user to the Browse Relief Requests screen.
     * @throws IOException if navigation fails
     */
    @FXML
    private void viewMoreRequests() throws IOException {
        App.setRoot("BrowseReliefRequest");
    }

    /**
     * Quickly accepts the first available relief request.
     * Checks whether a volunteer is logged in, finds the first
     * received request, and attempts to accept it.
     * Displays an alert with the result.
     */
    @FXML
    private void quickAccept() {
    User volunteer = app.getCurrentUser();

    if (volunteer == null) {
        showMessage("Not Logged In", "Please log in as a volunteer first.");
        return;
    }

    for (ReliefRequest request : ReliefRequestList.getInstance().getRequests()) {
        if (request.getStatus() == RequestStatus.RECEIVED) {
            boolean accepted = app.acceptRequest(request, volunteer);

            if (accepted) {
                showMessage(
                        "Request Accepted",
                        "You accepted a " + request.getType()
                                + " request. The victim has been notified."
                );
            } else {
                showMessage(
                        "Could Not Accept Request",
                        "This request could not be accepted."
                );
            }
            return;
        }
    }

    showMessage(
            "No Requests Available",
            "There are no open relief requests to accept right now."
    );
}
    /**
     * Finds an accepted request belonging to the current volunteer
     * and displays the victim's contact information.
     * Displays an appropriate message if no request is available
     * or contact information has not been provided.
     */
    @FXML
    private void callVictim() {
    User volunteer = app.getCurrentUser();

    if (volunteer == null) {
        showMessage("Not Logged In", "Please log in as a volunteer first.");
        return;
    }

    String volunteerName = volunteer.getFirstName()
            + " " + volunteer.getLastName();

    for (ReliefRequest request : ReliefRequestList.getInstance().getRequests()) {
        if (request.getStatus() == RequestStatus.ACCEPTED
                && volunteerName.equals(request.getAcceptedBy())) {

            String contact = request.getContactInformation();

            if (contact == null || contact.isBlank()) {
                contact = "No contact information was provided.";
            }

            showMessage(
                    "Victim Contact Information",
                    "Contact the victim using: " + contact
            );
            return;
        }
    }

    showMessage(
            "No Accepted Request",
            "Accept a relief request before contacting a victim."
    );
}

    /**
     * Displays an informational message to the user in an alert dialog.
     * @param title the title of the alert dialog
     * @param message the message content of the alert dialog
     */
    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
}

}
