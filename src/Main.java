import bar.Ingredient;
import bar.Receipts;
import bar.Stock;
import menus.MainMenu;

import java.util.ArrayList;

import static java.util.Arrays.asList;

public class Main {
    public static void main(String[] args) {


//        Receipts.receipts.put("Мохито", asList(new Ingredient("Вода", 2)));
//        Stock.stock.put("Вода", 100);

        new MainMenu().mainMenu();
    }
}