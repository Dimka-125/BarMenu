package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DatabaseConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/productdb";
    private static final String USER = "admin";
    private static final String PASSWORD = "password";
    public static int MAX_CONNECTIONS = 10;
    public static List<Connection> poolConnections = new ArrayList<>(MAX_CONNECTIONS);
    public static List<Connection> activeConnections = new ArrayList<>(MAX_CONNECTIONS);

    //    private static final String DRIVER = "org.postgresql.Driver"; //no usage
    static {
        for (int i = 0; i < MAX_CONNECTIONS; i++) {
            try {
                poolConnections.add(DriverManager.getConnection(URL, USER, PASSWORD));
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static Connection getConnection() throws SQLException {
        if (poolConnections.isEmpty()) {
            throw new SQLException("Пул пуст");
        }
        Connection connection = poolConnections.remove(poolConnections.size() - 1);
        activeConnections.add(connection);
        System.out.println("Активные коннекты: " + activeConnections.size());
        System.out.println("Коннектов в пуле: " + poolConnections.size());
        return connection;
    }

    public static void releaseConnection(Connection connection) {
        activeConnections.remove(connection);
        poolConnections.add(connection);
        System.out.println("Коннектов в пуле: " + poolConnections.size());
        System.out.println("Активных коннектов: " + activeConnections.size());
    }
}