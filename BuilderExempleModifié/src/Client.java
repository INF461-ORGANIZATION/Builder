import ExempleModifié.Directeur;

public class Client {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Directeur directeur = new Directeur();

        // construire pizza piquante
        System.out.println("............Pizza piquante fabriquée..............");
        directeur.construirePizzaPiquante().print();

        // construire pizza reine
        System.out.println("............Pizza reine fabriquée..............");
        directeur.construirePizzaReine().print();

        // construire pizza fromage
        System.out.println("............Pizza fromage fabriquée..............");
        directeur.construirePizzaFromage().print();
    }
}
