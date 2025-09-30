package database;
import bar.Ingredient;

import java.sql.*;
import java.util.List;

import static database.DatabaseConnection.getConnection;

//Создаем таблицу, если не создано
public class AddReceipts {
    public static void createReceiptTable() {
        String create = "CREATE TABLE IF NOT EXISTS Receipts (" +
                "id SERIAL PRIMARY KEY," +
                "name VARCHAR(20)  NOT NULL," +
                "ingredients VARCHAR(20) NOT NULL," +
                "quantity INTEGER NOT NULL," +
                "UNIQUE (name, ingredients)" +
                ")";


        try (Connection connection = getConnection();
             Statement statment = connection.createStatement()) {
            statment.execute(create);
            System.out.println("Таблица Receipts создана или уже существует.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Постоянно удаляем и вставляем данные в таблицу
    public static void insertReceipt(String name, List<Ingredient> ingredients) {

        String delete = "DELETE FROM Receipts WHERE name = ?";
        try (Connection connection = getConnection();
             PreparedStatement delStatement = connection.prepareStatement(delete)) {
            delStatement.setString(1, name);
            delStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }
        String insert = "INSERT INTO Receipts (name, ingredients,quantity) VALUES (?, ?,?) ";

        try (Connection connection = getConnection();
             PreparedStatement preStatment = connection.prepareStatement(insert)) {
            for (Ingredient ingredient : ingredients) {
            preStatment.setString(1, name);
            preStatment.setString(2, ingredient.getName());
            preStatment.setInt(3, ingredient.getQuantity());
            preStatment.executeUpdate(); }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Вывод+агрегация, если ингридиентов больше 1
    public static void loadReceipts() {
        String select = "SELECT name,STRING_AGG(ingredients || ' : ' || quantity,',')AS recipe " +
                "FROM Receipts " +
                "GROUP BY name";

        try (Connection conn = getConnection();
             Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(select)) {

            System.out.println("Данные из базы данных:");
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String recipe = resultSet.getString("recipe");
                System.out.println(name + ": " + recipe);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
