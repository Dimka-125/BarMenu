package menus;

import bar.Selling;
import bar.Warn;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainMenu {
   Scanner scanner = new Scanner(System.in);


    public void mainMenu() {
        System.out.println("Бар \"Ересь Хоруса\" :");
        System.out.println("Выберите 1 для работы с рецептами");
        System.out.println("Выберите 2 для работы со стоком");
        System.out.println("Выберите 3 для продажи");
        System.out.println("Выберите 4 для проверки стока");

int choice;
try {
    choice = scanner.nextInt();
} catch (InputMismatchException e) {
    System.out.println("Введите число");
    scanner.nextLine();
    mainMenu();
    return;
}
//Менюхи
        switch (choice) {
            case 1:
                new SubMenu().receiptsMenu();
                break;
            case 2:
                new SubMenu().stockMenu();
                break;
            case 3:
                new Selling().selling();
                break;
            case 4:
                new Warn().warn();
                break;
            default:
                System.out.println("Неверный выбор. Попробуйте снова.");
                mainMenu();

        }
}

    }

