package com.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.hurricane.App;
import com.location.Address;
import com.location.Coordinates;
import com.location.DrivingRoute;
import com.location.MapLocation;
import com.location.MapTools;
import com.model.EmergencyReliefApplication;
import com.model.Location;
import com.model.ReliefRequest;

import javafx.animation.PauseTransition;
import javafx.concurrent.Task;
import javafx.concurrent.Worker;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.web.WebView;
import javafx.util.Duration;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import javafx.scene.control.TextInputDialog;
import com.model.DataWriter;
import com.model.User;
import com.model.UserList;

/**
 * Controller for viewing the details of a relief request.
 * It displays the request's status, location, description, and volunteer information,
 * and provides functionality to add comments or delete the request.
 */
public class ViewReliefRequestController {

    /**
     * WebView for displaying the map with the request's location and route.
     */
    @FXML 
    private WebView webView;
     private MapLocation[] locationsToShow;
    private ArrayList<Coordinates> routePointsToShow;

    // Timeline Circles
    @FXML private Circle receivedCircle;
    @FXML private Circle acceptedCircle;
    @FXML private Circle progressCircle;
    @FXML private Circle completedCircle;

    // Timeline Labels
    @FXML private Label receivedLabel;
    @FXML private Label acceptedLabel;
    @FXML private Label progressLabel;
    @FXML private Label completedLabel;

    // Timeline Lines
    @FXML private Line receivedAcceptedLine;
    @FXML private Line acceptedProgressLine;
    @FXML private Line progressCompletedLine;

    // Timeline Colors
    private final Color COMPLETED_COLOR = Color.web("#0A3555");
    private final Color CURRENT_COLOR = Color.web("#5486BA");
    private final Color WAITING_COLOR = Color.web("#8FB5D8");

    // Request Details
    @FXML private Label requestSummaryLabel;
    @FXML private Label noRequestLabel;
    @FXML private Group requestContent;
    @FXML private Label mapTitleLabel;
    @FXML private Label peopleLabel;
    @FXML private Label locationLabel;
    @FXML private Label descriptionLabel;
    @FXML private Label volunteerUpdateLabel;
    
    /**
     * Initializes the controller by loading the selected or active relief request
     * and updating the display with its details, including status, location,
     * description, and volunteer information.
     */
    @FXML
    private void initialize() {

        /* Address userAddress = new Address(
                "1 Vendue Range",
                "Charleston",
                "SC",
                "29401"
        ); */

        ReliefRequest request = EmergencyReliefApplication.getInstance().getSelectedRequest();

        if (request == null) {
            request = EmergencyReliefApplication.getInstance().getActiveRequest();
        }

        if (request == null) {
            requestSummaryLabel.setText("No active request");
            requestContent.setVisible(false);
            noRequestLabel.setVisible(true);
            return;
        }

        requestContent.setVisible(true);
        noRequestLabel.setVisible(false);

        // Header (Medical, High severity, Urgency Critical)
        requestSummaryLabel.setText(
            formatEnum(request.getType().toString())
            + "  ·  " + formatEnum(request.getSeverity().toString()) + " severity"
            + "  ·  Urgency " + formatEnum(request.getUrgency().toString())
        );

        // Timeline
        updateStatus(request.getStatus().toString());

        // People and pets
        int people = request.getTotalPeople();
        String peopleText = people == 1 ? "1 person" : people + " people";
        int pets = request.getPets().size();
        if(pets > 0) {
            peopleText += "  ·  " + (pets == 1 ? "1 pet" : pets + " pets");
        }
        peopleLabel.setText(peopleText);
        
        // Location
        Location location = request.getLocation();
        locationLabel.setText(location == null ? "No location given" : formatLocation(location));

        // Description, including any person/pet notes
        String description = request.getDescription() == null ? "" : request.getDescription();
        descriptionLabel.setText(description.replace("\n\n", "\n"));

        // Volunteer info
        String volunteer = request.getAcceptedBy();
        boolean accepted = volunteer != null && !volunteer.isBlank();

        mapTitleLabel.setText(accepted ? volunteer + " is on the way" : "Your location");

        if (!request.getComments().isEmpty()) {
            ArrayList<String> comments = request.getComments();
            volunteerUpdateLabel.setText(comments.get(comments.size() - 1));
        } else if (accepted) {
            volunteerUpdateLabel.setText(volunteer + " accepted your request.");
        } else {
            volunteerUpdateLabel.setText("No volunteer has accepted your request yet.");
        }

        // Map loading
        webView.getEngine().getLoadWorker().stateProperty().addListener(
                (observable, oldState, newState) -> {
                    if (newState == Worker.State.SUCCEEDED) {
                        PauseTransition pause =
                                new PauseTransition(Duration.millis(250));

                        pause.setOnFinished(event -> {
                            showLocationsOnMap();
                            drawRouteOnMap();
                        });

                        pause.play();
                    }
                }
        );

        //showAddressOnMap(userAddress);
        if (location != null && location.getAddress() != null && !location.getAddress().isBlank()) {
            showAddressOnMap(new Address(
                    location.getAddress(),
                    location.getCity() == null ? "" : location.getCity(),
                    location.getState() == null ? "" : location.getState(),
                    location.getZip() == null ? "" : location.getZip()
            ));
        }
    }
    /**
     * Displays an alert with information about the volunteer who accepted the request.
     * If no volunteer has accepted the request, it informs the user accordingly.
     */
    @FXML
    private void showVolunteerInfo() {

        ReliefRequest request =
            EmergencyReliefApplication.getInstance().getSelectedRequest();

        if (request == null) {
            request = EmergencyReliefApplication.getInstance().getActiveRequest();
        }

        if (request == null || request.getAcceptedBy() == null
                || request.getAcceptedBy().isBlank()) {
            return;
        }

        String volunteerName = request.getAcceptedBy();

        User volunteer = null;

        // Find the volunteer using their saved full name
        for (User user : UserList.getInstance().getUsers()) {

            if (user != null
                    && (user.getFirstName() + " " + user.getLastName())
                    .equalsIgnoreCase(volunteerName)) {

                volunteer = user;
                break;
            }
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Volunteer Information");
        alert.setHeaderText(volunteerName);

        if (volunteer == null) {
            alert.setContentText(
                "Volunteer information is currently unavailable."
            );
        } else {

            String email = volunteer.getEmail() == null
                    || volunteer.getEmail().isBlank()
                    ? "Not provided" : volunteer.getEmail();

            String specialty = volunteer.getSpecialty() == null
                    || volunteer.getSpecialty().isBlank()
                    ? "Not provided" : volunteer.getSpecialty();

            String vehicle = volunteer.getVehicle() == null
                    || volunteer.getVehicle().isBlank()
                    ? "Not provided" : volunteer.getVehicle();

            alert.setContentText(
                "Name: " + volunteer.getFirstName() + " "
                        + volunteer.getLastName()
                + "\n\nEmail: " + email
                + "\n\nSpecialty: " + specialty
                + "\n\nVehicle: " + vehicle
            );
        }

        alert.showAndWait();
    }
    /**
     * Handles the action for adding a comment to the relief request.
     */
    @FXML
    private void handleAddComment() {

        ReliefRequest request =
            EmergencyReliefApplication.getInstance().getActiveRequest();

        if (request == null) {
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Add a Comment");
        dialog.setHeaderText("Send an update about your request");
        dialog.setContentText("Enter your comment:");

        Optional<String> result = dialog.showAndWait();

        if (result.isPresent() && !result.get().trim().isEmpty()) {

            String comment = result.get().trim();

            request.addComment(comment);

            if (DataWriter.saveReliefRequests()) {

                volunteerUpdateLabel.setText(comment);

            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Comment Error");
                alert.setHeaderText("Unable to save comment");
                alert.setContentText("Please try again.");
                alert.showAndWait();
            }
        }
    }

    /**
     * Handles the action for deleting the relief request.
     * Displays a confirmation dialog and deletes the request if confirmed.
     */
    @FXML
    private void handleDeleteRequest() {
        Alert confirmation = new Alert(AlertType.CONFIRMATION);
        confirmation.setTitle("Delete Request");
        confirmation.setHeaderText("Delete your relief request?");
        confirmation.setContentText(
            "Are you sure you want to cancel this request?"
        );

        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            ReliefRequest request =
                EmergencyReliefApplication.getInstance().getActiveRequest();

            boolean deleted =
                EmergencyReliefApplication.getInstance().deleteRequest(request);

            if (deleted) {
                try {
                    App.setRoot("VictimHome");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                Alert error = new Alert(AlertType.ERROR);
                error.setTitle("Unable to Delete");
                error.setHeaderText("Request could not be deleted");
                error.setContentText(
                    "Only your own unaccepted request can be cancelled."
                );
                error.showAndWait();
            }
        }
    }

    /**
     * Navigates the user back to the Victim Home screen.
     * @throws IOException if navigation fails
     */
   @FXML
    private void openMyRequests() throws IOException {
        App.setRoot("MyRequests");
    }

    // Turns enum names like "FIRE_PROTECTION" into "Fire protection"
    private String formatEnum(String value) {
        String text = value.replace("_", " ").toLowerCase();
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    // Joins the non-empty parts of a location, e.g. "123 Main St, Columbia, SC"
    private String formatLocation(Location location) {
        String[] parts = {
            location.getAddress(), location.getCity(), location.getState(), location.getZip()
        };
        String text = "";
        for (String part : parts) {
            if (part != null && !part.isBlank()) {
                text += text.isEmpty() ? part : ", " + part;
            }
        }
        return text.isEmpty() ? "No location given" : text;
    }

    /**
     * Shows a single address on the map
     * @param address The address to show
     */
    public void showAddressOnMap(Address address) {
        showAddressesOnMap(new Address[]{address});
    }

    /**
     * Shows an array of addresses on points on a map
     * @param addresses The array of addresses to show
     */
    public void showAddressesOnMap(Address[] addresses) {
        if (addresses == null || addresses.length == 0) {
            throw new IllegalArgumentException(
                    "You must provide at least one address."
            );
        }

        Task<MapLocation[]> task = new Task<>() {
            @Override
            protected MapLocation[] call() throws Exception {
                MapLocation[] locations = new MapLocation[addresses.length];

                for (int i = 0; i < addresses.length; i++) {
                    Coordinates coordinates = MapTools.getInstance()
                            .getCoordinates(addresses[i]);

                    locations[i] = new MapLocation(
                            addresses[i],
                            coordinates
                    );
                }

                return locations;
            }
        };

        task.setOnSucceeded(event -> {
            locationsToShow = task.getValue();
            loadMapPage();
        });

        task.setOnFailed(event -> {
            task.getException().printStackTrace();
        });

        Thread backgroundThread = new Thread(task);
        backgroundThread.setDaemon(true);
        backgroundThread.start();
    }

    /**
     * Loads the map page into the WebView and displays the specified locations.
     */
    private void loadMapPage() {
        String mapPage = App.class
                .getResource("map.html")
                .toExternalForm();

        webView.getEngine().load(mapPage);
    }

    /**
     * Displays the specified locations on the map using JavaScript.
     * This method constructs a JavaScript command to show the locations
     * and executes it in the WebView's engine.
     */
    private void showLocationsOnMap() {
        if (locationsToShow == null) {
            return;
        }

        StringBuilder javascript = new StringBuilder(
                "window.showLocations(["
        );

        for (int i = 0; i < locationsToShow.length; i++) {
            MapLocation location = locationsToShow[i];

            double latitude = location.getCoordinates().getLatitude();
            double longitude = location.getCoordinates().getLongitude();
            String address = location.getAddress().toString();

            javascript.append("{")
                    .append("latitude: ")
                    .append(latitude)
                    .append(", longitude: ")
                    .append(longitude)
                    .append(", address: ")
                    .append(makeJavaScriptString(address))
                    .append("}");

            if (i < locationsToShow.length - 1) {
                javascript.append(",");
            }
        }

        javascript.append("]);");

        webView.getEngine().executeScript(javascript.toString());
    }

    /**
     * Escapes a string for use in JavaScript by replacing backslashes and single quotes.
     * @param text the input string to escape
     * @return the escaped string suitable for JavaScript
     */
    private String makeJavaScriptString(String text) {
        return "'" + text
                .replace("\\", "\\\\")
                .replace("'", "\\'")
                + "'";
    }

    /**
     * Shows a route line on map from one address to another
     * @param startingAddress The address the route starts from
     * @param endingAddress The address the route ends on
     */
    public void showRouteOnMap(Address startingAddress, Address endingAddress) {
        Task<DrivingRoute> task = new Task<>() {
            @Override
            protected DrivingRoute call() throws Exception {
                return MapTools.getInstance()
                        .getDrivingRoute(startingAddress, endingAddress);
            }
        };

        task.setOnSucceeded(event -> {
            DrivingRoute route = task.getValue();

            locationsToShow = new MapLocation[]{
                    route.getStartingLocation(),
                    route.getEndingLocation()
            };

            routePointsToShow = route.getRoutePoints();

            loadMapPage();
        });

        task.setOnFailed(event -> {
            task.getException().printStackTrace();
        });

        Thread backgroundThread = new Thread(task);
        backgroundThread.setDaemon(true);
        backgroundThread.start();
    }

    /**
     * Draws the route on the map using the points obtained from the DrivingRoute.
     * This method constructs a JavaScript command to show the route and executes it
     * in the WebView's engine.
     */
    private void drawRouteOnMap() {
        if (routePointsToShow == null) {
            return;
        }

        StringBuilder javascript = new StringBuilder(
                "window.showRoute(["
        );

        for (int i = 0; i < routePointsToShow.size(); i++) {
            Coordinates point = routePointsToShow.get(i);

            javascript.append("[")
                    .append(point.getLatitude())
                    .append(",")
                    .append(point.getLongitude())
                    .append("]");

            if (i < routePointsToShow.size() - 1) {
                javascript.append(",");
            }
        }

        javascript.append("]);");

        webView.getEngine().executeScript(javascript.toString());
    }
    // Update Timeline Based on Request Status
    public void updateStatus(String status) {

        Circle[] circles = {
            receivedCircle,
            acceptedCircle,
            progressCircle,
            completedCircle
        };

        Label[] labels = {
            receivedLabel,
            acceptedLabel,
            progressLabel,
            completedLabel
        };

        Line[] lines = {
            receivedAcceptedLine,
            acceptedProgressLine,
            progressCompletedLine
        };

        int currentStage;

        switch (status.toUpperCase()) {

            case "RECEIVED":
                currentStage = 0;
                break;

            case "ACCEPTED":
            case "ASSIGNED":
                currentStage = 1;
                break;

            case "IN_PROGRESS":
                currentStage = 2;
                break;

            case "COMPLETED":
                currentStage = 3;
                break;

            default:
                currentStage = 0;
                break;
        }
        // Update Circles and Labels
        for (int i = 0; i < circles.length; i++) {

            if (circles[i] == null || labels[i] == null) {
                System.out.println(
                    "Missing timeline element at position " + i
                );
                continue;
            }

            if (i < currentStage) {

                // Completed
                circles[i].setFill(COMPLETED_COLOR);
                circles[i].setStroke(COMPLETED_COLOR);
                labels[i].setTextFill(COMPLETED_COLOR);

            } else if (i == currentStage) {

                // Current
                circles[i].setFill(CURRENT_COLOR);
                circles[i].setStroke(CURRENT_COLOR);
                labels[i].setTextFill(COMPLETED_COLOR);

            } else {

                // Waiting
                circles[i].setFill(Color.WHITE);
                circles[i].setStroke(WAITING_COLOR);
                labels[i].setTextFill(WAITING_COLOR);
            }
        }

        // Update Connecting Lines
        for (int i = 0; i < lines.length; i++) {

            if (lines[i] != null) {

                if (i < currentStage) {
                    lines[i].setStroke(COMPLETED_COLOR);
                } else {
                    lines[i].setStroke(WAITING_COLOR);
                }
            }
        }
    }
}
