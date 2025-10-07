package antimomandorino.u5w1d1.entities;

import lombok.Getter;

@Getter
public abstract class MenuItem {

    protected int calorie;
    protected double prezzo;

    public MenuItem(int calorie, double prezzo) {
        this.calorie = calorie;
        this.prezzo = prezzo;
    }
}
