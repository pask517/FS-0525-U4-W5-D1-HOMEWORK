package andreapascarella.u5d1homework.entities;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Menu {

    private List<Pizza> pizzas = new ArrayList<>();
    private List<Topping> toppings = new ArrayList<>();
    private List<Drink> drinks = new ArrayList<>();

    public Menu() {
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

    @Override
    public String toString() {
        return "Menu{" +
                "pizzas=" + pizzas +
                ", toppings=" + toppings +
                ", drinks=" + drinks +
                '}';
    }
}
