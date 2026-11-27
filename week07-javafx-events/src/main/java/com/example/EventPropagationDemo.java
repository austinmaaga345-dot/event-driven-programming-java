package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** Activity 1: Event filters (capturing) vs event handlers (bubbling). */
public class EventPropagationDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label logLabel = new Label("Click the button...");
        Button btn = new Button("Click Me!");
        VBox root = new VBox(20, logLabel, btn);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // 1. FILTER (capturing, top-down): fires BEFORE the button sees the event
        root.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println("1. [FILTER] Root intercepted the click!");
            // e.consume(); // uncomment to stop the event reaching the button
        });

        // 3. HANDLER on root (bubbling, bottom-up): fires AFTER the button
        root.addEventHandler(MouseEvent.MOUSE_CLICKED, e ->
            System.out.println("3. [HANDLER] Root saw the click bubbling up!"));

        // 2. HANDLER on the target button
        btn.setOnMouseClicked(e -> {
            System.out.println("2. [HANDLER] Button was clicked!");
            logLabel.setText("Button was clicked!");
        });

        primaryStage.setTitle("Event Propagation");
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}
