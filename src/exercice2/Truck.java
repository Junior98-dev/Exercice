package exercice2;

public class Truck extends Vehicule{
    private double cargoCapacity;
    private int numberOfAxles;


    public Truck(){super();};
    public Truck(String brand, int year, double cargoCapacity, int numberOfAxles) {
        super(brand,year);
        this.cargoCapacity = cargoCapacity;
        this.numberOfAxles = numberOfAxles;
    }

    @Override
    public String getInfo(){
        return super.getInfo() +
                ", Capacité : " + cargoCapacity +
                ", Essieux: " + numberOfAxles;
    }

    public void loadCargo(){
        System.out.println("Le camion charge du fret.");
    }
}
