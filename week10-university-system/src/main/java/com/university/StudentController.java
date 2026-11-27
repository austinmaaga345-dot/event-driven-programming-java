package com.university;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentController {
    @FXML private TextField regField;
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, String> colReg;
    @FXML private TableColumn<Student, String> colFirst;
    @FXML private TableColumn<Student, String> colLast;
    @FXML private Label statusLabel;
    @FXML private Button saveButton;

    private final ObservableList<Student> studentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colReg.setCellValueFactory(cd -> cd.getValue().regNumberProperty());
        colFirst.setCellValueFactory(cd -> cd.getValue().firstNameProperty());
        colLast.setCellValueFactory(cd -> cd.getValue().lastNameProperty());
        studentTable.setItems(studentList);

        // Binding: Save is disabled until every field has text
        saveButton.disableProperty().bind(
                regField.textProperty().isEmpty()
                        .or(firstNameField.textProperty().isEmpty())
                        .or(lastNameField.textProperty().isEmpty()));

        loadStudents();
    }

    @FXML
    private void handleSaveStudent() {
        String reg = regField.getText().trim();
        String fName = firstNameField.getText().trim();
        String lName = lastNameField.getText().trim();

        Task<Void> saveTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                String sql = "INSERT INTO students (registration_number, first_name, last_name, email) "
                           + "VALUES (?, ?, ?, ?)";
                try (Connection conn = DatabaseUtil.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, reg);
                    stmt.setString(2, fName);
                    stmt.setString(3, lName);
                    stmt.setString(4, reg + "@university.edu");
                    stmt.executeUpdate();
                }
                return null;
            }
        };

        // These handlers run on the JavaFX Application Thread
        saveTask.setOnSucceeded(e -> {
            statusLabel.setText("Student saved successfully!");
            regField.clear();
            firstNameField.clear();
            lastNameField.clear();
            loadStudents();
            AppState.getInstance().refresh(); // let the dashboard know
        });
        saveTask.setOnFailed(e ->
            statusLabel.setText("Save failed: " + saveTask.getException().getMessage()));

        statusLabel.setText("Saving...");
        Thread t = new Thread(saveTask);
        t.setDaemon(true);
        t.start();
    }

    private void loadStudents() {
        LoadStudentsTask task = new LoadStudentsTask();
        task.setOnSucceeded(e -> {
            studentList.setAll(task.getValue());
            statusLabel.setText("Loaded " + studentList.size() + " students from database.");
        });
        task.setOnFailed(e ->
            statusLabel.setText("Could not load students: " + task.getException().getMessage()));

        Thread t = new Thread(task);
        t.setDaemon(true);
        t.start();
    }
}
