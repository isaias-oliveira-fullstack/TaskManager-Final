package com.taskmanager.database;

import java.sql.*;

public class DatabaseConnection {
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:taskmanager-final.db");
    }
}