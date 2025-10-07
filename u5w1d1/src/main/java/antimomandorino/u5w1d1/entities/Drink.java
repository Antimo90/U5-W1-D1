package antimomandorino.u5w1d1.entities;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Drink extends MenuItem {

    private String nome;

    public Drink(String nome, int calorie, double prezzo) {
        super(calorie, prezzo);
        this.nome = nome;

    }

    @Override
    public String toString() {
        return "Drink{" +
                "nome='" + nome + '\'' +
                ", calorie=" + calorie +
                ", prezzo=" + prezzo +
                '}';
    }
}
