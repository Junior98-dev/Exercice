package exercice2;

public class Car extends Vehicule {

    private int numberOfDoors;
    private String transitionType;

    public Car(){
        super();
    };

    public Car(String brand, int year,  int numberOfDoors, String transitionType) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
        this.transitionType = transitionType;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", portes : " + numberOfDoors +
                ", Transmission : " + transitionType;

    }

    public void hook(){
        System.out.println("Bip Bip !");
    }
}
