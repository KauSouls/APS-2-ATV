package pizzas;

import ingredients.*;

public abstract class Pizza {
    String name;
    Dough dough;
    Sauce sauce;
    Veggies veggies[];
    Cheese cheese;
    Pepperoni pepperoni;
    Clams clams;

    public abstract void prepare();

    public void bake() {
        System.out.println("Baking for 25 minutes at 350");
    }

    public void cut() {
        System.out.println("Cutting the pizza into diagonal slices");
    }

    public void box() {
        System.out.println("Placing pizza in official PizzaStore box");
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("---- " + name + " ----\n");
        if (dough != null) {
            result.append(dough.getDescription() + "\n");
        }
        if (sauce != null) {
            result.append(sauce.getDescription() + "\n");
        }
        if (cheese != null) {
            result.append(cheese.getDescription() + "\n");
        }
        if (veggies != null) {
            for (Veggies veggie : veggies) {
                result.append(veggie.getDescription() + "\n");
            }
        }
        if (clams != null) {
            result.append(clams.getDescription() + "\n");
        }
        if (pepperoni != null) {
            result.append(pepperoni.getDescription() + "\n");
        }
        return result.toString();
    }
}
