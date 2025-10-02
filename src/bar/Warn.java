package bar;

import bar.Stock;
import java.util.Map;

//Предупреждаем о недостающих остатках
public class Warn {
    public void warn() {

        boolean replen = false;
        System.out.println("Всего на стоке: ");

        for (Map.Entry<String, Integer> entry : Stock.stock.entrySet()) {

            if (entry.getValue() < 5) {
                System.out.println(entry.getKey() + " Нуждается в пополнении");
                replen = true;
            }
        }
        if (!replen) {
            System.out.println("Товары в достатке");
        }


    }

}