// Example: Why call parent constructor from child
class Animal {
    String name;
    Animal(String name) {  // No default constructor
        this.name = name;
        System.out.println(name + " is an animal.");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);  // Explicit call to parent constructor
        System.out.println(name + " is a dog.");
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy");
        // Output: Buddy is an animal. Buddy is a dog.
    }
}