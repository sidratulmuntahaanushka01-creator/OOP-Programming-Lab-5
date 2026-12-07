class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class Main {
    public static void main(String[] args) {

        Person p1 = new Person("Abid", 20);
        Person p2 = new Person("Ohav", 22);

        System.out.println("Name: " + p1.name);
        System.out.println("Age: " + p1.age);

        System.out.println("Name: " + p2.name);
        System.out.println("Age: " + p2.age);
    }
}