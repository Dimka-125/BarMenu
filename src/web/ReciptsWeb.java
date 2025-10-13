package web;

import database.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ReciptsWeb {

    public static List<String> getAllReceipts() {
        String select = "SELECT name, STRING_AGG(ingredients || ' : ' || quantity, ',') AS recipe " +
                "FROM Receipts " +
                "GROUP BY name";

        List<String> receipts = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            connection = DatabaseConnection.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(select);

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String recipe = resultSet.getString("recipe");
                receipts.add(name + ": " + recipe);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                DatabaseConnection.releaseConnection(connection);
            }
        }
        return receipts;
    }
}