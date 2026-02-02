package andreapascarella.u5d1homework.config;

import andreapascarella.u5d1homework.entities.Drink;
import andreapascarella.u5d1homework.entities.Menu;
import andreapascarella.u5d1homework.entities.Pizza;
import andreapascarella.u5d1homework.entities.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigClass {

    @Bean(name = "Margherita")
    public Pizza getMargherita() {
        return new Pizza("Margherita");
    }

    @Bean(name = "Wursterita")
    public Pizza getWurstelMargherita() {
        Topping wurstel = this.getWurstel();
        Pizza wurstelMargherita = new Pizza("Wursterita");
        wurstelMargherita.addTopping(wurstel);
        wurstelMargherita.setName("Wursterita");
        return wurstelMargherita;
    }

    @Bean(name = "SalamiPizza")
    public Pizza getSalamiPizza() {
        Topping salami = this.getSalami();
        Pizza salamiPizza = new Pizza("Salami pizza");
        salamiPizza.addTopping(salami);
        return salamiPizza;
    }

    @Bean(name = "Cheese")
    public Topping getCheese() {
        return new Topping("Cheese", 92, 0.69);
    }

    @Bean(name = "Ham")
    public Topping getHam() {
        return new Topping("Ham", 35, 0.99);
    }

    @Bean(name = "Onions")
    public Topping getOnions() {
        return new Topping("Onions", 22, 0.69);
    }

    @Bean(name = "Wurstel")
    public Topping getWurstel() {
        return new Topping("Wurstel", 120, 1.49);
    }

    @Bean(name = "Salami")
    public Topping getSalami() {
        return new Topping("Salami", 86, 0.99);
    }

    @Bean(name = "Lemonade")
    public Drink getLemonade() {
        return new Drink("Lemonade(0,33l)", 128, 1.29);
    }

    @Bean(name = "Water")
    public Drink getWater() {
        return new Drink("Water(0,5l)", 0, 1.29);
    }

    @Bean(name = "Wine")
    public Drink getWine() {
        return new Drink("Wine(0,75l,13%)", 607, 7.49);
    }

    @Bean(name = "Menu")
    public Menu getMenu() {
        Menu menu = new Menu();
        menu.addPizzaToMenu(this.getMargherita());
        menu.addPizzaToMenu(this.getWurstelMargherita());
        menu.addPizzaToMenu(this.getSalamiPizza());
        menu.addToppingToMenu(this.getCheese());
        menu.addToppingToMenu(this.getHam());
        menu.addToppingToMenu(this.getOnions());
        menu.addToppingToMenu(this.getWurstel());
        menu.addToppingToMenu(this.getSalami());
        menu.addDrinkToMenu(this.getLemonade());
        menu.addDrinkToMenu(this.getWater());
        menu.addDrinkToMenu(this.getWine());
        return menu;
    }
}
