// Main class for testing inheritance
public class InheritanceExample {

    public static void main(String[] args) {
        // Create Dog object
        Dog dog = new Dog();
        dog.eat();  // Overridden: Dog eats bones
        dog.bark(); // Unique: The dog barks

        // Create Cat object
        Cat cat = new Cat();
        cat.eat();  // Overridden: Cat eats fish
        cat.meow(); // Unique: Meow
    }
}