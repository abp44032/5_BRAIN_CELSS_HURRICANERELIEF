package com.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BrowseSheltersController {

    @FXML private TextField searchField;
    @FXML private ScrollPane shelterScrollPane;
    @FXML private VBox shelterList;

    @FXML private Button allButton;
    @FXML private Button openButton;
    @FXML private Button medicalButton;
    @FXML private Button petsButton;
    @FXML private Button accessibleButton;

    private String selectedFilter = "All";

    private final List<Shelter> shelters = new ArrayList<>();

    private static class Shelter {
        String name;
        String address;
        String city;
        String state;
        String zip;
        int capacity;
        int available;
        String open;
        String close;
        List<String> accommodations;
        boolean currentlyOpen;

        Shelter(String name, String address, String city,
                String state, String zip, int capacity,
                int available, String open, String close,
                List<String> accommodations, boolean currentlyOpen) {

            this.name = name;
            this.address = address;
            this.city = city;
            this.state = state;
            this.zip = zip;
            this.capacity = capacity;
            this.available = available;
            this.open = open;
            this.close = close;
            this.accommodations = accommodations;
            this.currentlyOpen = currentlyOpen;
        }
    }

    @FXML
    public void initialize() {

        loadShelters();

        // Search as the user types
        searchField.textProperty().addListener(
            (observable, oldValue, newValue) -> displayShelters()
        );

        // Keep the list inside its scrolling area
        shelterScrollPane.setFitToWidth(true);
        shelterScrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
        );

        displayShelters();
        updateFilterAppearance();
    }

    private void loadShelters() {

        shelters.add(new Shelter(
            "Columbia Community Shelter",
            "123 Main St", "Columbia", "SC", "29201",
            100, 38, "08:00", "20:00",
            Arrays.asList("Medical", "Pets", "Accessible"), true
        ));

        shelters.add(new Shelter(
            "Downtown Emergency Shelter",
            "456 Elm St", "Columbia", "SC", "29201",
            150, 92, "09:00", "21:00",
            Arrays.asList(), true
        ));

        shelters.add(new Shelter(
            "Charleston Family Relief Shelter",
            "100 Harbor View Dr", "Charleston", "SC", "29401",
            120, 85, "00:00", "23:59",
            Arrays.asList("Medical", "Pets", "Accessible"), true
        ));

        shelters.add(new Shelter(
            "Charleston Community Support Center",
            "200 Kingfisher Ave", "Charleston", "SC", "29403",
            80, 54, "08:00", "20:00",
            Arrays.asList(), true
        ));

        shelters.add(new Shelter(
            "North Charleston Relief Shelter",
            "300 Cooper River Rd", "North Charleston", "SC", "29405",
            90, 76, "08:00", "20:00",
            Arrays.asList("Pets"), true
        ));

        shelters.add(new Shelter(
            "Summerville Emergency Shelter",
            "400 Oak Grove Rd", "Summerville", "SC", "29483",
            100, 63, "08:00", "20:00",
            Arrays.asList("Accessible"), true
        ));

        shelters.add(new Shelter(
            "Beaufort Community Shelter",
            "500 Broad River Rd", "Beaufort", "SC", "29902",
            75, 42, "08:00", "20:00",
            Arrays.asList("Pets"), true
        ));

        shelters.add(new Shelter(
            "Myrtle Beach Relief Center",
            "600 Coastal Way", "Myrtle Beach", "SC", "29577",
            110, 21, "08:00", "20:00",
            Arrays.asList("Pets", "Accessible"), true
        ));

        shelters.add(new Shelter(
            "Florence Emergency Shelter",
            "700 Palmetto Park Dr", "Florence", "SC", "29501",
            100, 71, "08:00", "20:00",
            Arrays.asList("Medical", "Accessible"), true
        ));

        shelters.add(new Shelter(
            "Sumter Family Shelter",
            "800 Magnolia St", "Sumter", "SC", "29150",
            85, 50, "08:00", "20:00",
            Arrays.asList("Accessible"), false
        ));
    }

    // Filter button actions

    @FXML
    private void selectAll() {
        selectFilter("All");
    }

    @FXML
    private void selectOpen() {
        selectFilter("Open");
    }

    @FXML
    private void selectMedical() {
        selectFilter("Medical");
    }

    @FXML
    private void selectPets() {
        selectFilter("Pets");
    }

    @FXML
    private void selectAccessible() {
        selectFilter("Accessible");
    }

    private void selectFilter(String filter) {
        selectedFilter = filter;
        updateFilterAppearance();
        displayShelters();
    }

    private void updateFilterAppearance() {

        Button[] buttons = {
            allButton, medicalButton,
            petsButton, accessibleButton
        };

        String[] names = {
            "All", "Medical", "Pets", "Accessible"
        };

        for (int i = 0; i < buttons.length; i++) {

            boolean selected = names[i].equals(selectedFilter);

            buttons[i].setStyle(
                selected
                    ? "-fx-background-color: #5486BA;" +
                      "-fx-background-radius: 22;" +
                      "-fx-border-color: #1E4D7B;" +
                      "-fx-border-radius: 22;" +
                      "-fx-text-fill: #0A2540;" +
                      "-fx-font-size: 12;" +
                      "-fx-font-weight: bold;"
                    : "-fx-background-color: white;" +
                      "-fx-background-radius: 22;" +
                      "-fx-border-color: #1E4D7B;" +
                      "-fx-border-radius: 22;" +
                      "-fx-text-fill: #0A2540;" +
                      "-fx-font-size: 12;" +
                      "-fx-font-weight: bold;"
            );
        }
    }

    // Display shelters matching the search and selected filter

    private void displayShelters() {

        shelterList.getChildren().clear();

        String search = searchField.getText() == null
                ? ""
                : searchField.getText().toLowerCase().trim();

        for (Shelter shelter : shelters) {

            boolean matchesSearch =
                shelter.name.toLowerCase().contains(search) ||
                shelter.city.toLowerCase().contains(search) ||
                shelter.zip.contains(search);

            boolean matchesFilter =
                selectedFilter.equals("All") ||
                (selectedFilter.equals("Open") && shelter.currentlyOpen) ||
                shelter.accommodations.contains(selectedFilter);

            if (matchesSearch && matchesFilter) {
                shelterList.getChildren().add(createShelterCard(shelter));
            }
        }
    }

    // Create an individual shelter card

    private String getShelterImage(String name) {
    switch (name) {
        case "Columbia Community Shelter":
            return "columbiacommunity.png";
        case "Downtown Emergency Shelter":
            return "downtownemergency.png";
        case "Charleston Family Relief Shelter":
            return "charlestonfamily.png";
        case "Charleston Community Support Center":
            return "charlestoncommunity.png";
        case "North Charleston Relief Shelter":
            return "northcharleston.png";
        case "Summerville Emergency Shelter":
            return "summervilleemergency.png";
        case "Beaufort Community Shelter":
            return "beaufortcommunity.png";
        case "Myrtle Beach Relief Center":
            return "myrtlebeach.png";
        case "Florence Emergency Shelter":
            return "florenceemergency.png";
        case "Sumter Family Shelter":
            return "sumterfamily.png";
        default:
            return null;
        }
    }

    private HBox createShelterCard(Shelter shelter) {

        HBox card = new HBox(8);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(9));
        card.setPrefWidth(404);
        card.setMinHeight(145);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 18;" +
            "-fx-border-color: #D5DDE5;" +
            "-fx-border-radius: 18;"
        );

        // Image placeholder
        StackPane imagePlaceholder = new StackPane();
        imagePlaceholder.setPrefSize(100, 125);
        imagePlaceholder.setMinSize(100, 125);
        imagePlaceholder.setMaxSize(100, 125);
        imagePlaceholder.setStyle(
            "-fx-background-color: #DCEAF4;" +
            "-fx-background-radius: 13;" +
            "-fx-border-color: #AABCCC;" +
            "-fx-border-radius: 13;"
        );
        String imageName = getShelterImage(shelter.name);

        if (imageName != null) {
            var imageUrl = getClass().getResource(
                "/com/hurricane/images/" + imageName
        );

        if (imageUrl != null) {
            Image image = new Image(imageUrl.toExternalForm());
            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(100);
            imageView.setFitHeight(125);
            imageView.setPreserveRatio(false);

            Rectangle clip = new Rectangle(100, 125);
            clip.setArcWidth(26);
            clip.setArcHeight(26);
            imageView.setClip(clip);

            imagePlaceholder.getChildren().add(imageView);
            }
        }

        // Shelter information
        VBox information = new VBox(2);
        information.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(information, Priority.ALWAYS);

        Label name = new Label(shelter.name);
        name.setWrapText(true);
        name.setStyle(
            "-fx-font-family: 'Agency FB';" +
            "-fx-font-size: 16;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #0A2540;"
        );

        Label address = new Label(
            shelter.address + ", " + shelter.city + ", " +
            shelter.state + " (" + shelter.zip + ")"
        );
        address.setWrapText(true);
        address.setStyle(
            "-fx-font-family: 'Agency FB';" +
            "-fx-font-size: 13;" +
            "-fx-text-fill: #0A2540;"
        );

        Label capacity = new Label(
            "Capacity: " + shelter.capacity +
            "   |   Available: " + shelter.available
        );
        capacity.setWrapText(true);
        capacity.setStyle(
            "-fx-font-family: 'Agency FB';" +
            "-fx-font-size: 15;" +
            "-fx-text-fill: #0A2540;"
        );

        // Highlight available spaces
        Label hours = new Label(
            "Hours: " + shelter.open + " - " + shelter.close
        );
        hours.setStyle(
            "-fx-font-family: 'Agency FB';" +
            "-fx-font-size: 15;" +
            "-fx-text-fill: #0A2540;"
        );

        // Accommodation tags
        FlowPane tags = new FlowPane();
        tags.setHgap(5);
        tags.setVgap(4);
        tags.setAlignment(Pos.CENTER_LEFT);

        for (String accommodation : shelter.accommodations) {

            Label tag = new Label(accommodation);
            tag.setMinWidth(Region.USE_PREF_SIZE);
            tag.setPadding(new Insets(2, 8, 2, 8));
            tag.setStyle(
                "-fx-background-color: #DCE4EB;" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: #1E4D7B;" +
                "-fx-border-radius: 16;" +
                "-fx-text-fill: #0A2540;" +
                "-fx-font-size: 12;" +
                "-fx-font-weight: bold;"
            );

            tag.setMouseTransparent(true);
            tags.getChildren().add(tag);
        }

        information.getChildren().addAll(
            name, address, capacity, hours, tags
        );

        // Plus sign - visual placeholder for now
        Button plusButton = new Button("+");
        plusButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #0A2540;" +
            "-fx-font-size: 25;" +
            "-fx-font-weight: bold;"
        );

        plusButton.setFocusTraversable(false);

        card.getChildren().addAll(
            imagePlaceholder,
            information,
            plusButton
        );

        return card;
    }
}
