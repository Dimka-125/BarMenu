import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

//Смотрим и добавляем сток
public class Stock {

    public static Map<String, Integer> stock = new HashMap();


    public void stock() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите 1: Добавить, 2: Посмотреть");
        int choice;
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Неверный ввод");
            scanner.nextLine();
            Main.MainMenu();
            scanner.close();
            return;
        }


        switch (choice) {
            case 1:
                while (true) {
                    scanner.nextLine();
                    System.out.println("Введите ингридиент");
                    String stockIngridient = scanner.nextLine();

                    System.out.println("Введите количество");
                    int quantity = scanner.nextInt();

                    stock.put(stockIngridient, quantity);

                    System.out.println("Ингридент добавлен");
                    System.out.println("Нажмите Y для продолжения или N для выхода");
                    System.out.println(stock);
                    if (scanner.next().equals("N")) {
                        stock();
                    }
                }
            case 2:
                boolean found = false;
                System.out.println("Всего на стоке: ");

                for (Map.Entry<String, Integer> entry : stock.entrySet()) {
                    System.out.println("Ингридиент:");
                    System.out.println(entry.getKey());
                    System.out.println("Количество:");
                    System.out.println(entry.getValue());
                    found = true;

                }
                if (!found) {
                    stock();
                }

            default:
                Main.MainMenu();

        }
    }
}
