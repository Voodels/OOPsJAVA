public class InheritanceTypesExample {

    // Base classes for examples
    static class Animal {
        void eat() {
            System.out.println("Animal eats");
        }
    }

    static class Mammal extends Animal {
        void walk() {
            System.out.println("Mammal walks");
        }
    }

    // 1. Single Inheritance: Dog extends Animal
    static class Dog extends Animal {
        void bark() {
            System.out.println("Dog barks");
        }
    }

    // 2. Multilevel Inheritance: Puppy extends Dog (Dog -> Animal -> Puppy)
    static class Puppy extends Dog {
        void play() {
            System.out.println("Puppy plays");
        }
    }

    // 3. Hierarchical Inheritance: Cat and Dog both extend Animal
    static class Cat extends Animal {
        void meow() {
            System.out.println("Cat meows");
        }
    }

    // 4. Multiple Inheritance via Interfaces
    interface Swimmable {
        void swim();
    }

    interface Flyable {
        void fly();
    }

    // Duck implements both interfaces (multiple inheritance)
    static class Duck extends Animal implements Swimmable, Flyable {
        @Override
        public void swim() {
            System.out.println("Duck swims");
        }

        @Override
        public void fly() {
            System.out.println("Duck flies");
        }
    }

    // Simulating Diamond Problem (hypothetical, not compilable in Java)
    // In C++, this would cause issues, but Java avoids it.
    // interface A { void show(); }
    // interface B extends A { }
    // interface C extends A { }
    // class D implements B, C { @Override void show() { ... } } // No conflict

    public static void main(String[] args) {
        System.out.println("=== 1. Single Inheritance ===");
        Dog dog = new Dog();
        dog.eat(); // From Animal
        dog.bark(); // Own method

        System.out.println("\n=== 2. Multilevel Inheritance ===");
        Puppy puppy = new Puppy();
        puppy.eat(); // From Animal
        puppy.bark(); // From Dog
        puppy.play(); // Own method

        System.out.println("\n=== 3. Hierarchical Inheritance ===");
        Cat cat = new Cat();
        cat.eat(); // From Animal
        cat.meow(); // Own method

        // Dog already shown above

        System.out.println("\n=== 4. Multiple Inheritance (via Interfaces) ===");
        Duck duck = new Duck();
        duck.eat(); // From Animal
        duck.swim(); // From Swimmable
        duck.fly(); // From Flyable

        System.out.println("\n=== Diamond Problem Explanation ===");
        System.out.println("Java avoids diamond problem by:");
        System.out.println("- Single class inheritance.");
        System.out.println("- Interfaces with no implementations.");
        System.out.println("- Classes resolve conflicts by implementing methods themselves.");
    }
}