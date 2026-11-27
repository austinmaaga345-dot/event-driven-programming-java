package com.university;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class MainController {
    @FXML private StackPane centerPane;

    @FXML
    public void initialize() {
        showDashboard(); // start on the dashboard
    }

    @FXML
    private void showDashboard() { loadView("DashboardView.fxml"); }

    @FXML
    private void showStudents() { loadView("StudentView.fxml"); }

    private void loadView(String fxml) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource(fxml));
            centerPane.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
