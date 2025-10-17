// Superclass -> The superclass (or parent class) is the base class from which other classes inherit.
// It defines common properties and behaviors. In Java, only one public class per file is allowed,
// and it must match the filename (here, Animal.java). Subclasses in the same file can't be public
// to avoid conflicts, but they can be package-private (default access).
public class Animal{

    // Common method that can be inherited or overridden
    void eat(){
        System.out.println("This animal eats food.");
    }
}

// Subclasses -> These are child classes that extend the superclass, inheriting its methods.
// They can override methods for specific behavior and add their own. No 'public' here because
// only one public class per file; these are package-private, accessible within the package.
class Dog extends Animal{
    // Constructor -> A constructor initializes the object. Here, no parameters needed,
    // but you can add if required. 'super()' calls the parent constructor implicitly.
    Dog() {
        // super(); // Optional, calls Animal's default constructor
    }

    // Unique method for Dog
    void bark(){
        System.out.println("The dog barks.");
    }

    // Overridden method -> Provides specific implementation for Dog.
    // @Override ensures it's correctly overriding the parent method.
    @Override
    void eat(){
        System.out.println("The dog eats bones.");
    }
}

class Cat extends Animal{
    // Constructor for Cat
    Cat() {
        // super(); // Implicit call to parent
    }

    // Unique method for Cat
    void meow(){
        System.out.println("Meow");
    }

    // Overridden eat method
    @Override
    void eat(){
        System.out.println("The cat eats fish.");
    }
}
