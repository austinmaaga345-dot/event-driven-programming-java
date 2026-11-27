package com.university;

import javafx.application.Platform;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Shared, observable dashboard state (LO3 + LO4).
 * The scheduler calls refresh() every 5 seconds on a background thread; the
 * dashboard simply binds its labels to these properties and never talks to the
 * scheduler or database directly (decoupled).
 */
public final class AppState {
    private static final AppState INSTANCE = new AppState();
    public static AppState getInstance() { return INSTANCE; }

    private final IntegerProperty studentCount = new SimpleIntegerProperty(0);
    private final StringProperty lastUpdated = new SimpleStringProperty("never");
    private final StringProperty dbStatus = new SimpleStringProperty("Not checked yet");

    private AppState() {}

    public IntegerProperty studentCountProperty() { return studentCount; }
    public StringProperty lastUpdatedProperty() { return lastUpdated; }
    public StringProperty dbStatusProperty() { return dbStatus; }

    /** Safe to call from any thread. Does the DB work off the UI thread. */
    public void refresh() {
        try {
            int count = queryStudentCount();                      // background thread
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            Platform.runLater(() -> {                             // UI thread
                studentCount.set(count);
                lastUpdated.set(time);
                dbStatus.set("Connected");
            });
        } catch (Exception e) {
            String msg = e.getMessage();
            Platform.runLater(() -> dbStatus.set("Database unavailable: " + msg));
        }
    }

    private int queryStudentCount() throws SQLException {
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM students");
             ResultSet rs = stmt.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }
}
