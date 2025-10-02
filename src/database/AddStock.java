package database;

import java.sql.*;


public class AddStock {
    //Создаем таблицу, если не создано
    public static void createStockTable() {
        String create = "CREATE TABLE IF NOT EXISTS Stock (" +
                "id SERIAL PRIMARY KEY," +
                "name VARCHAR(20) UNIQUE NOT NULL," +
                "quantity INTEGER NOT NULL" +
                ")";
        Connection connection = null;
        Statement statement = null;

        try {
            connection = DatabaseConnection.getConnection();

            statement = connection.createStatement();
            statement.execute(create);
            System.out.println("Таблица Stock создана или уже существует.");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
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

    //Добавлем товары на сток, если товар есть, то апдейтим
    public static void insertStock(String name, int quantity) {
        String insert = "INSERT INTO Stock (name, quantity) VALUES (?, ?) " +
                "ON CONFLICT (name) " +
                "DO UPDATE SET quantity = Stock.quantity + EXCLUDED.quantity";

        Connection connection = null;
        PreparedStatement preStatement = null;

        try {
            connection = DatabaseConnection.getConnection();
            preStatement = connection.prepareStatement(insert);
            preStatement.setString(1, name);
            preStatement.setInt(2, quantity);
            preStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (preStatement != null) {
                try {
                    preStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (connection != null) {
                    DatabaseConnection.releaseConnection(connection);
                }
            }
        }
    }

    //Вывод. Вроде кривого отображения быть не должно
    public static void loadStock() {
        String select = "SELECT name, quantity FROM Stock";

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
                int quantity = resultSet.getInt("quantity");
                System.out.println(name + ": " + quantity);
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
                }
                if (connection != null) {
                    DatabaseConnection.releaseConnection(connection);
                }
            }
        }
    }
}

