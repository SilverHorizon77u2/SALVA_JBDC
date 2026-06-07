package com.example.salva_jbdc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {
    private static final String URL = "jdbc:sqlite:students.db";

    public static Connection connect() {
        try {
            Connection conn = DriverManager.getConnection(URL);
            createTableIfMissing(conn);
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void createTableIfMissing(Connection conn) {
        String query = "CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "course TEXT, " +
                "year_level TEXT);"; // Changed to TEXT to match String enum storage
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
