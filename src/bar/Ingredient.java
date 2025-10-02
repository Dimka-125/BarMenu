package bar;

//Отдельные рецепты, которые добавлять в список будет в рецептах
public class Ingredient {
    private String name;
    private int quantity;

    public Ingredient(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;

    }
    public String getName() {
        return name;
    }
    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return name + " " + quantity;
    }
}
