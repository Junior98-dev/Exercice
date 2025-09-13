package exercice2;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Automatique");
        Motorcycle moto = new Motorcycle("Yamaha", 2021, 600, true);
        Truck truck = new Truck("Volvo", 2020, 12.5, 4);

        System.out.println(car.getInfo());
        car.hook();

        System.out.println(moto.getInfo());
        moto.wheelie();

        System.out.println(truck.getInfo());
        truck.loadCargo();
    }
}
