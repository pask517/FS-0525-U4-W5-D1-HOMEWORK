package andreapascarella.u5d1homework.entities;

import andreapascarella.u5d1homework.U5d1homeworkApplication;
import lombok.Getter;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Menu {

    private static List<Pizza> pizzas;
    private static List<Topping> toppings;
    private static List<Drink> drinks;
    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(U5d1homeworkApplication.class);
    Pizza margherita = (Pizza) ctx.getBean("Margherita");
    Pizza pizzaWithWurstel = (Pizza) ctx.getBean("Wursterita");
    Pizza pizzaWithSalami = (Pizza) ctx.getBean("Wursterita");
    Topping cheese = (Topping) ctx.getBean("Cheese");
    Topping ham = (Topping) ctx.getBean("Ham");
    Topping onions = (Topping) ctx.getBean("Onions");
    Topping wurstel = (Topping) ctx.getBean("Wurstel");
    Topping salami = (Topping) ctx.getBean("Salami");
    Drink lemonade = (Drink) ctx.getBean("Lemonade");
    Drink water = (Drink) ctx.getBean("Water");
    Drink wine = (Drink) ctx.getBean("Wine");

    public Menu() {
        pizzas = new ArrayList<>();
        toppings = new ArrayList<>();
        drinks = new ArrayList<>();
        this.addPizzaToMenu(margherita);
        this.addPizzaToMenu(pizzaWithWurstel);
        this.addPizzaToMenu(pizzaWithSalami);
        this.addToppingToMenu(cheese);
        this.addToppingToMenu(ham);
        this.addToppingToMenu(onions);
        this.addToppingToMenu(wurstel);
        this.addToppingToMenu(salami);
        this.addDrinkToMenu(lemonade);
        this.addDrinkToMenu(water);
        this.addDrinkToMenu(wine);
    }

    public static String printallMenu() {
        return "Menu{" +
                "pizzas=" + pizzas +
                ", toppings=" + toppings +
                ", drinks=" + drinks +
                '}';
    }

    public void addPizzaToMenu(Pizza pizza) {
        pizzas.add(pizza);
    }

    public void addToppingToMenu(Topping topping) {
        toppings.add(topping);
    }

    public void addDrinkToMenu(Drink drink) {
        drinks.add(drink);
    }


}
