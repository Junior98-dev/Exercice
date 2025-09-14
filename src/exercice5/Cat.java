package exercice5;

public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String species, int age) {
        this(species, age, true);
    }
    public Cat(String species, int age, boolean isIndoor) {
        super(species, age);
        this.isIndoor = isIndoor;
    }
    public Cat(String species) {
        this(species, 1, false);
    }
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

}
