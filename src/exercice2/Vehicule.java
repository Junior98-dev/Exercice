package exercice2;

public class Vehicule {
    protected String brand;
    protected int year;

    //Add constructor
    public Vehicule(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public Vehicule() {

    }

    public void start(){
        System.out.println("Starting Vehicule");
    }
    public void stop(){
        System.out.println("Stopping Vehicule");
    }
    public void info(){
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    public String getInfo(){
        return "Brand: " + brand + ", Year: " + year;
    }

    //Si tu n’appelles pas super(), Java appelle automatiquement le constructeur par défaut du parent (erreur si absent).

    //Les champs private du parent ne sont pas accessibles directement en sous-classe.

    //En Java, l’héritage est toujours public. La différence est dans la visibilité des membres (public vs protected vs private).
}
