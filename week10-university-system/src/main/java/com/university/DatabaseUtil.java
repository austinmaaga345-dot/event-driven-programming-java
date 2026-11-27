package com.university;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** The bridge between the Java app and MySQL. */
public class DatabaseUtil {
    private static final String URL = env("DB_URL", "jdbc:mysql://localhost:3306/university_db");
    private static final String USER = env("DB_USER", "root");
    // Never commit a real password to GitHub. Set the DB_PASSWORD environment variable instead.
    private static final String PASSWORD = env("DB_PASSWORD", "your_password");

    private static String env(String key, String fallback) {
        String v = System.getenv(key);
        return (v == null || v.isEmpty()) ? fallback : v;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
