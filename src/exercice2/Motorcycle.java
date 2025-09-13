package exercice2;

public class Motorcycle extends Vehicule {

    private int engineSize;
    private boolean hasWindshield;

    public Motorcycle(String brand, int year, int engineSize, boolean hasWindshield) {
        super(brand, year);
        this.engineSize = engineSize;
        this.hasWindshield = hasWindshield;
    }
    public Motorcycle() {
        super();
    }

    @Override
    public String getInfo(){
        return super.getInfo() +
                ", Moteur : " + engineSize +
                ", pare-brise : " + hasWindshield;
    }

    public void wheelie(){
        System.out.println("La moto fait un wheeling !");
    }
}
