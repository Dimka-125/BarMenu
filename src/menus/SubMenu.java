package menus;

import bar.Receipts;
import bar.Stock;
import database.AddReceipts;
import database.AddStock;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SubMenu {
        Scanner scanner = new Scanner(System.in);

        //Сабка рецептов
        public void receiptsMenu() {
            System.out.println("1. Добавить рецепт");
            System.out.println("2. Просмотр всех рецептов");
            System.out.println("3. Поиск рецепта по названию");
            System.out.println("4. Загрузить из БД");
            System.out.println("5. Добавить в БД");
            System.out.println("5. Удаление коктейля");
            System.out.println("Любая другая цифра для возврата в главное меню");
            System.out.print("Выберите действие: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Неверный выбор");
                scanner.nextLine();
                receiptsMenu();
                return;
            }

            Receipts receipts = new Receipts();

            switch (choice) {
                case 1:
                    receipts.addReceipt();
                    break;
                case 2:
                    receipts.viewAllReceipts();
                    break;
                case 3:
                    receipts.searchReceipt();
                    break;
                    case 4:
                AddReceipts.loadReceipts();
                receiptsMenu();
                break;
                case 5:
                    AddReceipts.createReceiptTable();
                    receipts.saveReceiptToDB();
                    System.out.println("Данные сохранены в базу данных.");
                    receiptsMenu();
                    break;
                    case 6:
                        Receipts.deleteReceipt();
                        receiptsMenu();
                default:
                    System.out.println("Неверный выбор");
                    new MainMenu().mainMenu();
            }
        }

        //Сабка стока
        public void stockMenu() {
            System.out.println("1. Добавить ингредиент");
            System.out.println("2. Просмотр склада");
            System.out.println("3. Загрузить из БД");
            System.out.println("4. Сохранить в БД");
            System.out.println("5. Удаление товара");
            System.out.println("Любая другая цифра для возврата в главное меню");
            System.out.print("Выберите действие: ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Введите число");
                scanner.nextLine();
                stockMenu();
                return;
            }

            Stock stock = new Stock();

            switch (choice) {
                case 1:
                    stock.addIngredient();
                    break;
                case 2:
                    stock.viewStock();
                    break;
                case 3:
                    AddStock.loadStock();
                    stockMenu();
                    break;
                case 4:
                    AddStock.createStockTable();
                    stock.saveToDB();
                    System.out.println("Данные сохранены в базу данных.");
                    stockMenu();
                    break;
                    case 5:
                        Stock.deleteStock();
                        stock.viewStock();
                        break;
                default:
                    System.out.println("Неверный выбор");
                    new MainMenu().mainMenu();
            }
        }
    }
