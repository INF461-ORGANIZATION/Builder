package Exemple;

public class Directeur {
    //contruire pizza reine
    public Pizza construirePizzaPiquante() {
        MonteurPizza pissaP = new MonteurPizzaPiquante();
        return pissaP.getPizza();
    }

    //contruire pizza piquante
    public Pizza construirePizzaReine() {
        MonteurPizza pizzaReine = new MonteurPizzaReine();
        return pizzaReine.getPizza();
    }

}
