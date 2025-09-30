package database;

import java.sql.*;

public class DatabaseConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/productdb";
    private static final String USER = "admin";
    private static final String PASSWORD = "password";
//    private static final String DRIVER = "org.postgresql.Driver"; //no usage

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }


}