package antimomandorino.u5w1d1.entities;

import lombok.Getter;

import java.util.List;

@Getter
public class Pizza extends MenuItem {

    private String nome;
    private List<Topping> toppingList;
    private boolean isXl = false;

    public Pizza(String nome, int calorie, double prezzo, List<Topping> toppingList, boolean isXl) {
        super(calorie, prezzo);
        this.nome = nome;
        this.toppingList = toppingList;
        this.isXl = isXl;
    }


    @Override
    public String toString() {
        return "Pizza{" +
                "nome='" + nome + '\'' +
                ", toppingList=" + toppingList +
                ", isXl=" + isXl +
                ", calorie=" + calorie +
                ", prezzo=" + prezzo +
                '}';
    }
}
