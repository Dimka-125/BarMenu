package database;

import bar.Ingredient;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AddReceipts {
    public static void createReceiptTable() {
        String create = "CREATE TABLE IF NOT EXISTS Receipts (" +
                "id SERIAL PRIMARY KEY," +
                "name VARCHAR(20)  NOT NULL," +
                "ingredients VARCHAR(20) NOT NULL," +
                "quantity INTEGER NOT NULL," +
                "UNIQUE (name, ingredients)" +
                ")";

        Connection connection = null;
        Statement statment = null;

        try {
            connection = DatabaseConnection.getConnection();
            statment = connection.createStatement();
            statment.execute(create);
            System.out.println("Таблица Receipts создана или уже существует.");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (statment != null) {
                try {
                    statment.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (connection != null) {
                    DatabaseConnection.releaseConnection(connection);
                }
            }
        }
    }

    //Постоянно удаляем и добавляем данные в таблицу
    public static void insertReceipt(String name, List<Ingredient> ingredients) {

        String delete = "DELETE FROM Receipts WHERE name = ?";

        Connection connection = null;
        PreparedStatement delStatement = null;

        try {
            connection = DatabaseConnection.getConnection();
            delStatement = connection.prepareStatement(delete);
            delStatement.setString(1, name);
            delStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        } finally {
            if (delStatement != null) {
                try {
                    delStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (connection != null) {
                    DatabaseConnection.releaseConnection(connection);
                }
            }
        }
        String insert = "INSERT INTO Receipts (name, ingredients,quantity) VALUES (?, ?,?) ";

        PreparedStatement preStatment = null;

        try {
            connection = DatabaseConnection.getConnection();
            preStatment = connection.prepareStatement(insert);
            for (Ingredient ingredient : ingredients) {
                preStatment.setString(1, name);
                preStatment.setString(2, ingredient.getName());
                preStatment.setInt(3, ingredient.getQuantity());
                preStatment.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (preStatment != null) {
                try {
                    preStatment.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (connection != null) {
                    DatabaseConnection.releaseConnection(connection);
                }
            }
        }
    }

    //Вывод+агрегация, если ингридиентов больше 1
    public static void loadReceipts() {
        String select = "SELECT name,STRING_AGG(ingredients || ' : ' || quantity,',')AS recipe " +
                "FROM Receipts " +
                "GROUP BY name";

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            connection = DatabaseConnection.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(select);

            System.out.println("Данные из базы данных:");
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String recipe = resultSet.getString("recipe");
                System.out.println(name + ": " + recipe);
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
                if (statement != null) {
                    try {
                        statement.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    if (connection != null) {
                        DatabaseConnection.releaseConnection(connection);
                    }
                }
            }
        }
    }
}
