package bar;

import menus.MainMenu;
import bar.Stock;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Selling {
    public void selling() {
        Scanner scanner = new Scanner(System.in);

        // Список коктейлей
        List<String> cocktailNames = new ArrayList<String>(Receipts.receipts.keySet());

        if (cocktailNames.isEmpty()) {
            System.out.println("Нет доступных коктейлей.");
            return;
        }

        System.out.println("Доступные коктейли:");
        for (int i = 0; i < cocktailNames.size(); i++) {
            System.out.println((i + 1) + ". " + cocktailNames.get(i));
        }

        System.out.print("Введите номер коктейля для продажи: ");
        int choice;
        try {
            choice = scanner.nextInt();
        } catch (Exception e) {
            System.out.println("Неверный ввод.");
            scanner.nextLine();
            return;
        }

        if (choice < 1 || choice > cocktailNames.size()) {
            System.out.println("Неверный номер.");
            return;
        }

        String cocktailName = cocktailNames.get(choice - 1);
        List<Ingredient> ingredients = Receipts.receipts.get(cocktailName);

        // Проверка стока
        for (Ingredient ingredient : ingredients) {
            String name = ingredient.getName();
            int need = ingredient.getQuantity();

            if (!Stock.stock.containsKey(name)) {
                System.out.println("Нет ингредиента: " + name);
                return;
            }

            int available = Stock.stock.get(name);
            if (available < need) {
                System.out.println("Не хватает ингредиента: " + name);
                return;
            }
        }

        // Списываем со стока. Только теперь проходимся по списру ингридиентов
        for (Ingredient ingredient : ingredients) {
            String name = ingredient.getName();
            int need = ingredient.getQuantity();
            Stock.stock.put(name, Stock.stock.get(name) - need);
        }

        System.out.println("Коктейль " + cocktailName + " продан!");
        new MainMenu().mainMenu();
    }
}