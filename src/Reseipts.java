import java.util.*;


//Класс и метод для рецептов
public class Reseipts {
    public static Map<String, List<Object>> receipts = new HashMap<>();


    public void go() {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Выберите 1: добавить рецепт");
        System.out.println("Выберите 2: просмотр всех рецептов");
        System.out.println("Выберите 3: поиск рецепта по названию");

        int choise;
        try {
            choise = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Неверный ввод");
            scanner.nextLine();
            Main.MainMenu();
            scanner.close();
            return;
        }

        switch (choise) {
            case 1:                                                     //добавляем коктейли

                while (true) {
                    System.out.println("Введите название коктейля: ");
                    String name = scanner.nextLine();                   //Стринговый ключ коктейля
                    if (name.equals("0")) {
                        go();
                    } else if (receipts.containsKey(name)) {
                        System.out.println("Такой коктейль уже есть. N если нужно остановить программу");
                        String choose = scanner.nextLine();
                        if (choose.equals("N")) {
                            break;
                        } else {
                            continue;
                        }
                    }
                    List<Object> ingridients = new ArrayList<>();               // Object для ингридиента и количества
                    while (true) {
                        System.out.println("Введите список ингридиентов (N для возврата)");
                        String contains = scanner.nextLine();

                        if (contains.equals("N")) {
                            break;
                        }
                        System.out.println("Введите количество (отображается в ед.)");

                        Integer quantity = scanner.nextInt();
                        scanner.nextLine();

                        ingridients.add(contains + "-" + quantity);
                    }
                    receipts.put(name, ingridients);
                    System.out.println("Рецепт добавлен! " + receipts);
                    go();
                }
            case 2:                                                   //вывод всего


                System.out.println(receipts.keySet() + ":" + receipts.values());
                for (Map.Entry<String, List<Object>> entry : receipts.entrySet()) {
                    System.out.println("Наименование:");
                    System.out.println(entry.getKey());
                    System.out.println("Состав:");
                    System.out.println(entry.getValue());
                }
                go();

            case 3:                                                 //поиск по названию
                System.out.println("Введите название коктейля: ");
                String n = scanner.nextLine();
                boolean found = false;
                for (Map.Entry<String, List<Object>> entry : receipts.entrySet()) {
                    String key = entry.getKey();
                    if (key.contains(n)) {

                        System.out.println(entry.getKey());

                        System.out.println(entry.getValue());
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("Коктейля нет в системе");
                }
                go();


            default:
                System.out.println("Again");
                Main.MainMenu();
                break;
        }
    }
}



