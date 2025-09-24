import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


//Продажа
public class Selling {


    public void selling() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите коктейль для продажи: ");


        //Попытка сопоставить номера коктелям
        int cocktailCount = 1;
        Map<Integer, String> cocktailMap = new HashMap<>();
        for (String entry : Reseipts.receipts.keySet()) {
            System.out.println((cocktailCount++) + " " + entry);
            cocktailMap.put(cocktailCount, entry);
        }

        System.out.println("Введите номер коктейля: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
            if (choice <= 0 || choice >= cocktailCount) {
                System.out.println("Такого коктейля нет");
                Main.MainMenu();
                return;
            }
        } catch (NumberFormatException e) {        //Перехватили ошибку, когда введен символ
            System.out.println("Неверный ввод");
            selling();
            return;
        }

        //Сопоставляем имя коктейля и ингридиентов из рецепта
        String cocktailName = cocktailMap.get(cocktailCount);
        List<Object> ingridients = Reseipts.receipts.get(cocktailName);

        boolean enoughIngridients = true;
        Map<String, Integer> ingridientsMap = new HashMap<>();  //Карта ингридиентов для их парсинга

        for (Object ingridientObject : ingridients) {
            String ingridientString = ingridientObject.toString();
            String[] ingridientArray = ingridientString.split("-");

            String name = ingridientArray[0];
            int quantityReq = Integer.parseInt(ingridientArray[1]);

            ingridientsMap.put(name, quantityReq);

            if (Stock.stock.get(name) == null) {
                System.out.println("Ингридиента вовсе нет на остатках");
                Main.MainMenu();
                return;
            }
            if (Stock.stock.get(name) < quantityReq) {
                enoughIngridients = false;
                System.out.println("Недостаточно ингридиента: " + name);
            }


        }
//Вычитание ингридиентов из остатков, после продажи. Обновление мапы стока.
        if (!enoughIngridients) {
            System.out.println("Коктейль не продан");
            Main.MainMenu();
        } else {
            for (Map.Entry<String, Integer> entry : ingridientsMap.entrySet()) {
                String name = entry.getKey();
                int quantityReq = entry.getValue();
                int quantityStock = Stock.stock.get(name);
                Stock.stock.put(name, quantityStock - quantityReq);
            }
            System.out.println("Коктейль продан: " + cocktailName);
            Main.MainMenu();
        }
    }
}




