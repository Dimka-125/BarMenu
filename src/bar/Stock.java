package bar;
import database.AddStock;
import menus.SubMenu;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Stock {
    public static Map<String, Integer> stock = new HashMap<>();
    public void addIngredient() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите ингредиент: ");
        String ingredientName = scanner.next();
        System.out.println("Введите количество: ");
        int quantity = scanner.nextInt();
        Stock.stock.put(ingredientName, Stock.stock.getOrDefault(ingredientName, 0) + quantity);
        System.out.println("Ингредиент добавлен.");
        new SubMenu().stockMenu();
    }

    public void viewStock() {
        System.out.println("Всего на складе:");
        for (var entry : Stock.stock.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        new SubMenu().stockMenu();
    }

    public void saveToDB() {
        for (var entry : Stock.stock.entrySet()) {
            AddStock.insertStock(entry.getKey(), entry.getValue());
        }
    }

    public static void deleteStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите товара: ");
        for (var entry : Stock.stock.entrySet()) {
            if (entry.getKey().contains(scanner.nextLine())) {
                Stock.stock.remove(entry.getKey());
                System.out.println("Товар удален");
                new SubMenu().stockMenu();
            }
            System.out.println("Такого товара нет");
            new SubMenu().stockMenu();

            }
        }
    }
