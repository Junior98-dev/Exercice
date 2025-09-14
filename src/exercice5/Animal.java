package exercice5;

class Animal {
    private String species;
    private int age;

    public Animal(String species, int age) {
        this.species = species;
        this.age = age;
    }

    public void makeSound() {
        System.out.println("Some generic animal sound");
    }
}
