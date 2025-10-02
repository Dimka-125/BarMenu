package bar;
import database.AddReceipts;
import menus.SubMenu;

import java.util.*;

//Добавляем ингридиенты из соседнего класса, дальше та же логика
public class Receipts {
    public static Map<String, List<Ingredient>> receipts = new HashMap<>();
    public void addReceipt() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите название коктейля: ");
        String name = scanner.nextLine();
        if (Receipts.receipts.containsKey(name)) {
            System.out.println("Такой коктейль уже есть.");
            new SubMenu().receiptsMenu();
            return;
        }

        List<Ingredient> ingredients = new ArrayList<>();
        while (true) {
            System.out.println("Введите ингредиент (N для возврата): ");
            String ingredientName = scanner.nextLine();
            if (ingredientName.equals("N")) {
                break;
            }
            System.out.println("Введите количество: ");
            int quantity = scanner.nextInt();
            scanner.nextLine();
            ingredients.add(new Ingredient(ingredientName, quantity));
        }
        Receipts.receipts.put(name, ingredients);
        System.out.println("Рецепт добавлен: " + Receipts.receipts);
        new SubMenu().receiptsMenu();
    }

    public void viewAllReceipts() {
        for (var entry : Receipts.receipts.entrySet()) {
            System.out.println("Коктейль: " + entry.getKey());
            System.out.println("Ингредиенты: " + entry.getValue());
        }
        new SubMenu().receiptsMenu();
    }

    public void searchReceipt() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите название коктейля: ");
        String search = scanner.nextLine();
        boolean found = false;
        for (var entry : Receipts.receipts.entrySet()) {
            if (entry.getKey().contains(search)) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Коктейль не найден.");
        }
        new SubMenu().receiptsMenu();
    }
    public void saveReceiptToDB() {
        for (var entry : Receipts.receipts.entrySet()) {
            AddReceipts.insertReceipt(entry.getKey(), entry.getValue());
        }
    }
    public static void deleteReceipt() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите название коктейля: ");
        for (var entry : Receipts.receipts.entrySet()) {
            if (entry.getKey().contains(scanner.nextLine())) {
                Receipts.receipts.remove(entry.getKey());
                System.out.println("Коктейль удален.");
                new SubMenu().receiptsMenu();
            }
            System.out.println("Коктейль не найден.");
            new SubMenu().receiptsMenu();
            }
        }
    }
