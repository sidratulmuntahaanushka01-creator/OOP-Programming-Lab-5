class Dog {
    String name;
    String breed;

    Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    void setName(String name) {
        this.name = name;
    }

    void setBreed(String breed) {
        this.breed = breed;
    }
}

public class Dogs {
    public static void main(String[] args) {

        Dog d1 = new Dog("Tommy", "Labrador");
        Dog d2 = new Dog("Bruno", "Poodle");

        d1.setName("micky");
        d1.setBreed("Bulldog");

        d2.setName("rocky");
        d2.setBreed("German Shepherd");

        System.out.println("Dog 1 Name: " + d1.name);
        System.out.println("Dog 1 Breed: " + d1.breed);

        System.out.println("Dog 2 Name: " + d2.name);
        System.out.println("Dog 2 Breed: " + d2.breed);
    }
}
