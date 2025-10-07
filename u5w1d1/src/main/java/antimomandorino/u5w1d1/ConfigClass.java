package antimomandorino.u5w1d1;

import antimomandorino.u5w1d1.entities.Drink;
import antimomandorino.u5w1d1.entities.Menu;
import antimomandorino.u5w1d1.entities.Pizza;
import antimomandorino.u5w1d1.entities.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ConfigClass {

    @Bean(name = "toppings_pomodoro")
    public Topping toppingPomodoroBean() {
        return new Topping("Pomodoro", 10, 0);
    }

    @Bean(name = "toppings_formaggio")
    public Topping toppingFormaggioBean() {
        return new Topping("Mozzarella", 120, 1.50);
    }

    @Bean(name = "toppings_salame")
    public Topping toppingSalameBean() {
        return new Topping("Salame", 90, 0.80);
    }

    @Bean(name = "toppings_peperoni")
    public Topping toppingPeperoniBean() {
        return new Topping("Peperoni", 24, 1.20);
    }

    @Bean(name = "toppings_prosciutto")
    public Topping toppingProsciuttoBean() {
        return new Topping("Prosciutto", 40, 0.80);
    }


    @Bean(name = "pizza_margherita")
    public Pizza pizzaMargheritaBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingPomodoroBean());
        tList.add(toppingFormaggioBean());
        return new Pizza("Pizza Margherita", 500, 5.00, tList, false);
    }

    @Bean(name = "pizza_salame_peperoni")
    public Pizza pizzaSalamePeperoniBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingPomodoroBean());
        tList.add(toppingFormaggioBean());
        tList.add(toppingSalameBean());
        tList.add(toppingPeperoniBean());
        return new Pizza("Hawaiian Pizza", 900, 8.50, tList, false);
    }


    @Bean(name = "pizza_prosciutto")
    public Pizza pizzaProsciuttoBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingPomodoroBean());
        tList.add(toppingFormaggioBean());
        tList.add(toppingProsciuttoBean());
        return new Pizza("Salami Pizza", 750, 8.00, tList, false);
    }

    @Bean(name = "pizza_xl")
    public Pizza pizzaXlBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingPomodoroBean());
        tList.add(toppingFormaggioBean());

        return new Pizza("Salami Pizza XL", 1200, 12.50, tList, true);
    }

    @Bean(name = "acqua")
    public Drink acquaBean() {
        return new Drink("Acqua", 0, 1.00);
    }

    @Bean(name = "vino")
    public Drink vinoBean() {
        return new Drink("Vino", 700, 12.00);
    }

    @Bean(name = "birra")
    public Drink birraBean() {
        return new Drink("Birra", 500, 4.00);
    }

    @Bean(name = "menu")
    public Menu menuBean() {
        List<Pizza> pizzaList = new ArrayList<>();
        List<Drink> drinkList = new ArrayList<>();
        List<Topping> toppingsList = new ArrayList<>();

        pizzaList.add(pizzaMargheritaBean());
        pizzaList.add(pizzaSalamePeperoniBean());
        pizzaList.add(pizzaProsciuttoBean());
        pizzaList.add(pizzaXlBean());

        drinkList.add(acquaBean());
        drinkList.add(birraBean());
        drinkList.add(vinoBean());

        toppingsList.add(toppingPomodoroBean());
        toppingsList.add(toppingFormaggioBean());
        toppingsList.add(toppingSalameBean());
        toppingsList.add(toppingPeperoniBean());
        toppingsList.add(toppingProsciuttoBean());

        return new Menu(pizzaList, drinkList, toppingsList);
    }
}
