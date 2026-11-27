package com.university;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/** Dashboard only BINDS to AppState; it knows nothing about the scheduler or database. */
public class DashboardController {
    @FXML private Label studentCountLabel;
    @FXML private Label lastUpdatedLabel;
    @FXML private Label dbStatusLabel;

    @FXML
    public void initialize() {
        AppState state = AppState.getInstance();
        studentCountLabel.textProperty().bind(state.studentCountProperty().asString());
        lastUpdatedLabel.textProperty().bind(state.lastUpdatedProperty());
        dbStatusLabel.textProperty().bind(state.dbStatusProperty());
    }
}
