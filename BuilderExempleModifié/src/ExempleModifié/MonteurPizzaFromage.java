package ExempleModifié;

public class MonteurPizzaFromage extends MonteurPizza {
    public void monterPate() {
        pizza.setPate("fine");
    }

    public void monterSauce() {
        pizza.setSauce("tomate");
    }

    public void monterGarniture() {
        pizza.setGarniture("fromage");
    }

}
