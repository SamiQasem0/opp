// Part 1: Abstract Class Animal
public abstract class Animal {
    String name;
    int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method (must be implemented by subclasses)
    public abstract void makeSound();

    // Concrete method
    public void eat() {
        System.out.println(name + " is eating...");
    }
}
