package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/** Activity 3: Drag and drop. */
public class DragDropDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Drag source
        Label itemToDrag = new Label("Drag Me");
        itemToDrag.setStyle("-fx-background-color: #f39c12; -fx-padding: 10; "
                + "-fx-font-size: 16px; -fx-text-fill: white;");

        // Drop target
        Rectangle dropZone = new Rectangle(200, 100);
        dropZone.setFill(Color.LIGHTGRAY);
        dropZone.setStroke(Color.GRAY);
        dropZone.setStrokeWidth(2);
        Label dropLabel = new Label("Drop Here!");
        VBox dropContainer = new VBox(10, dropZone, dropLabel);
        dropContainer.setStyle("-fx-alignment: center;");

        // SOURCE: drag detected
        itemToDrag.setOnDragDetected(event -> {
            Dragboard db = itemToDrag.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(itemToDrag.getText());
            db.setContent(content);
            event.consume();
        });

        // TARGET: declare that we accept the drag
        dropZone.setOnDragOver(event -> {
            if (event.getGestureSource() != dropZone && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });

        // Visual feedback
        dropZone.setOnDragEntered(event -> {
            if (event.getGestureSource() != dropZone && event.getDragboard().hasString()) {
                dropZone.setFill(Color.LIGHTGREEN);
            }
        });
        dropZone.setOnDragExited(event -> dropZone.setFill(Color.LIGHTGRAY));

        // TARGET: dropped
        dropZone.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasString()) {
                dropLabel.setText("Dropped: " + db.getString());
                itemToDrag.setDisable(true);
                success = true;
            }
            event.setDropCompleted(success);
            event.consume();
        });

        VBox root = new VBox(30, itemToDrag, dropContainer);
        root.setStyle("-fx-padding: 30; -fx-alignment: center;");
        primaryStage.setTitle("Drag and Drop Demo");
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}
