package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** Activity 4: firing and listening for a custom event. */
public class CustomEventDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        Button loginBtn = new Button("Login");
        Label statusLabel = new Label("Please log in.");

        VBox root = new VBox(15, usernameField, loginBtn, statusLabel);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // FIRE the custom event
        loginBtn.setOnAction(e -> {
            String username = usernameField.getText();
            if (!username.isEmpty()) {
                root.fireEvent(new LoginSuccessEvent(username));
            } else {
                statusLabel.setText("Username cannot be empty.");
            }
        });

        // LISTEN for the custom event (decoupled from the button)
        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event -> {
            System.out.println("Custom Event Received! User logged in: " + event.getUsername());
            statusLabel.setText("Welcome back, " + event.getUsername() + "!");
            usernameField.clear();
        });

        primaryStage.setTitle("Custom Event Demo");
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}
