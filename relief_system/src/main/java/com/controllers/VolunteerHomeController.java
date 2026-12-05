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

    @FXML 
    private void openCard1() throws IOException {
        openRequest(0);
    }

    @FXML
    private void openCard2() throws IOException {
        openRequest(1);
    }

    @FXML
    private void openCard3() throws IOException {
        openRequest(2);
    }

    private void openRequest(int index) throws IOException {
        if (index >= openRequests.size()) {
            return;
        }
        app.setSelectedRequest(openRequests.get(index));
        VolunteerRequestDetailsController.backScreen = "VolunteerHome";
        App.setRoot("VolunteerRequestDetails");
    }

    @FXML
    private void viewMoreRequests() throws IOException {
        App.setRoot("BrowseReliefRequest");
    }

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

    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
}

}
