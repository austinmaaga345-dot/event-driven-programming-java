package com.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** Activity 2: the fix. Run slow work in a Task. */
public class TaskDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Ready");
        Button startButton = new Button("Start Background Task");

        startButton.setOnAction(e -> {
            statusLabel.setText("Processing...");
            startButton.setDisable(true); // prevent double-clicking

            Task<Void> task = new Task<>() {
                @Override
                protected Void call() throws Exception {
                    // Runs on a BACKGROUND thread. Never touch UI nodes directly here.
                    Thread.sleep(2500);

                    // If you must update the UI from inside call(), use Platform.runLater:
                    Platform.runLater(() -> statusLabel.setText("Almost done..."));

                    Thread.sleep(2500);
                    return null;
                }
            };

            // NOTE: setOnSucceeded handlers already run on the JavaFX Application Thread,
            // so no Platform.runLater is needed here.
            task.setOnSucceeded(event -> {
                statusLabel.setText("Task Complete!");
                startButton.setDisable(false);
            });
            task.setOnFailed(event -> {
                statusLabel.setText("Task failed: " + task.getException().getMessage());
                startButton.setDisable(false);
            });

            Thread t = new Thread(task);
            t.setDaemon(true);
            t.start();
        });

        VBox root = new VBox(20, startButton, statusLabel);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");
        primaryStage.setTitle("Task Demo - The Fix");
        primaryStage.setScene(new Scene(root, 400, 200));
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}
