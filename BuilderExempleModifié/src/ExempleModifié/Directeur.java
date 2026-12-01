package ExempleModifié;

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

    //contruire pizza fromage
    public Pizza construirePizzaFromage() {
        MonteurPizza pizzaFromage = new MonteurPizzaFromage();
        return pizzaFromage.getPizza();
    }
}
