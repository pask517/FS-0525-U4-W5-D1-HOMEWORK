package andreapascarella.u5d1homework.entities;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Pizza {
    Topping tomato = new Topping("Tomato", 0, 0);
    Topping cheese = new Topping("Cheese", 92, 0.69);
    private String name;
    private List<Topping> toppings = new ArrayList<>();

    private int calories;

    private double price;

    public Pizza(String name) {
        this.name = name;
        this.toppings.add(tomato);
        this.toppings.add(cheese);
        this.calories = 1012;
        this.price = 4.99;
    }

    public void addTopping(Topping topping) {
        this.name += " + " + topping.getName();
        this.toppings.add(topping);
        this.price += topping.getPrice();
        this.calories += topping.getCalories();
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "name='" + name + '\'' +
                ", toppings=" + toppings +
                ", calories=" + calories +
                ", price=" + price +
                '}';
    }

    public void setName(String name) {
        this.name = name;
    }
}
