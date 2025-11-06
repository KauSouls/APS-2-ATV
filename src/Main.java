import stores.*;
import pizzas.Pizza;

public class Main {
    public static void main(String[] args) {
        PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();
        
        System.out.println("========================================");
        System.out.println("Ethan ordered a Cheese Pizza from NY");
        System.out.println("========================================");
        Pizza pizza = nyStore.orderPizza("cheese");
        System.out.println(pizza);
        
        System.out.println("\n========================================");
        System.out.println("Joel ordered a Cheese Pizza from Chicago");
        System.out.println("========================================");
        pizza = chicagoStore.orderPizza("cheese");
        System.out.println(pizza);
        
        System.out.println("\n========================================");
        System.out.println("Ethan ordered a Clam Pizza from NY");
        System.out.println("========================================");
        pizza = nyStore.orderPizza("clam");
        System.out.println(pizza);
        
        System.out.println("\n========================================");
        System.out.println("Joel ordered a Clam Pizza from Chicago");
        System.out.println("========================================");
        pizza = chicagoStore.orderPizza("clam");
        System.out.println(pizza);
        
        System.out.println("\n========================================");
        System.out.println("Ethan ordered a Veggie Pizza from NY");
        System.out.println("========================================");
        pizza = nyStore.orderPizza("veggie");
        System.out.println(pizza);
        
        System.out.println("\n========================================");
        System.out.println("Joel ordered a Pepperoni Pizza from Chicago");
        System.out.println("========================================");
        pizza = chicagoStore.orderPizza("pepperoni");
        System.out.println(pizza);
    }
}
