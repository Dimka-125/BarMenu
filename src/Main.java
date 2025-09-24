import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MainMenu();
    }

    public static void MainMenu() {
        // Объявление объектов и заглушки для рецепта и склада

        Scanner scanner = new Scanner(System.in);
        Reseipts reseipts = new Reseipts();
//        Reseipts.receipts.put("Мохито", Arrays.asList("Вода-2"));
//        Reseipts.receipts.put("Лонг", Arrays.asList("Сок-2"));
        Stock stock = new Stock();
//        Stock.stock.put("Вода", 100);
//        Stock.stock.put("Лед", 1);
//        Stock.stock.put("Сок", 1);
        Warn warn = new Warn();
        Selling selling = new Selling();


        //Менюшка
        System.out.println("Выберите 1 для работы с рецептами");
        System.out.println("Выберите 2 для работы со стоком");
        System.out.println("Выберите 3 для продажи");
        System.out.println("Выберите 4 для проверки стока");

        int choose;
        try {
            choose = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Неверный ввод");
            scanner.nextLine();
            MainMenu();
            scanner.close();
            return;
        }
        switch (choose) {
            case 1:

                reseipts.go();
            case 2:

                stock.stock();

            case 3:
                selling.selling();

            case 4:
                warn.warn();

            default:

                System.out.println("Sorry. You are wrong");
                MainMenu();


        }
        scanner.close();
    }
}


