package exercice5;

public class Dog extends Animal {
    private String breed;

    public Dog(String species, int age, String breed) {
        super(species, age);
        this.breed = breed;
    }

    public Dog(String species, int age){
        this(species, age, "Milou");
    }
    public Dog(String species){
        this(species, 1, "Milou");
    }

}
