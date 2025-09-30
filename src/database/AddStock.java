package database;

import java.sql.*;

import static database.DatabaseConnection.getConnection;

public class AddStock {
    //Создаем таблицу, если не создано
    public static void createStockTable() {
        String create = "CREATE TABLE IF NOT EXISTS Stock (" +
                "id SERIAL PRIMARY KEY," +
                "name VARCHAR(20) UNIQUE NOT NULL," +
                "quantity INTEGER NOT NULL" +
                ")";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(create);
            System.out.println("Таблица Stock создана или уже существует.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Добавлем товары на сток, если товар есть, то апдейтим
    public static void insertStock(String name, int quantity) {
        String insert = "INSERT INTO Stock (name, quantity) VALUES (?, ?) " +
                "ON CONFLICT (name) " +
                "DO UPDATE SET quantity = Stock.quantity + EXCLUDED.quantity";

        try (Connection connection = getConnection();
             PreparedStatement preStatement = connection.prepareStatement(insert)) {
            preStatement.setString(1, name);
            preStatement.setInt(2, quantity);
            preStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Вывод. Вроде кривого отображения быть не должно
    public static void loadStock() {
        String select = "SELECT name, quantity FROM Stock";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(select)) {

            System.out.println("Данные из базы данных:");
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                int quantity = resultSet.getInt("quantity");
                System.out.println(name + ": " + quantity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

