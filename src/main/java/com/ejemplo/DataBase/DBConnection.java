package com.ejemplo.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
    private static final String urlConnection = "jdbc:mysql://localhost:3306/example";
    private static final String user = "root";
    private static final String password = "12345";
    public static Connection connection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(
                    urlConnection,
                    user,
                    password);
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            return conn;
        }
    }
}
