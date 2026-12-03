package com.controllers;

import java.util.ArrayList;

import com.hurricane.App;
import com.location.Address;
import com.location.Coordinates;
import com.location.DrivingRoute;
import com.location.MapLocation;
import com.location.MapTools;

import javafx.animation.PauseTransition;
import javafx.concurrent.Task;
import javafx.concurrent.Worker;
import javafx.fxml.FXML;
import javafx.scene.web.WebView;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class ViewReliefRequestController {

    // Map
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

    
    @FXML
    private void initialize() {

        Address userAddress = new Address(
                "1 Vendue Range",
                "Charleston",
                "SC",
                "29401"
        );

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

        showAddressOnMap(userAddress);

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

    private void loadMapPage() {
        String mapPage = App.class
                .getResource("map.html")
                .toExternalForm();

        webView.getEngine().load(mapPage);
    }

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
