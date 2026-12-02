package com.controllers;

import javafx.fxml.FXML;
import javafx.scene.web.WebView;

public class ViewReliefRequestController {

    @FXML
    private WebView mapView;

    @FXML
    public void initialize() {
        mapView.getEngine().load(
            getClass().getResource("/com/hurricane/map.html")
                .toExternalForm()
        );
    }
}
