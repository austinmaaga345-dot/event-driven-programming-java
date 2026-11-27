package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** Activity 1: the BAD way. Blocking the JavaFX Application Thread freezes the UI. */
public class FreezeDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Ready");
        Button freezeButton = new Button("Freeze the UI!");

        // BAD: Thread.sleep() inside the event handler blocks the UI thread.
        freezeButton.setOnAction(e -> {
            statusLabel.setText("Processing...");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            statusLabel.setText("Done!");
        });

        VBox root = new VBox(20, freezeButton, statusLabel);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");
        primaryStage.setTitle("The Freeze Demo");
        primaryStage.setScene(new Scene(root, 400, 200));
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}
