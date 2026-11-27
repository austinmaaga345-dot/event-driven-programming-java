package com.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

/** Activity 2: InvalidationListener vs ChangeListener (console only). */
public class ListenerDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        Person person = new Person();

        // 1. InvalidationListener: "something changed"
        person.nameProperty().addListener(observable ->
            System.out.println("1. [InvalidationListener] Name was changed!"));

        // 2. ChangeListener: gives old and new values
        person.nameProperty().addListener((observable, oldValue, newValue) ->
            System.out.println("2. [ChangeListener] Name changed from '"
                    + oldValue + "' to '" + newValue + "'"));

        System.out.println("--- Setting name to Alice ---");
        person.setName("Alice");
        System.out.println("\n--- Setting name to Bob ---");
        person.setName("Bob");
        System.out.println("\n--- Setting name to Bob (same value) ---");
        person.setName("Bob"); // neither listener fires

        Platform.exit(); // no window is shown, so end the app
    }

    public static void main(String[] args) { launch(args); }
}
