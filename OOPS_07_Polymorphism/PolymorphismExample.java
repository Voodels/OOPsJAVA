public class PolymorphismExample {

    // Compile-time Polymorphism: Method Overloading
    // Calculator class with overloaded add methods (same name, different parameters)
    static class Calculator {
        public int add(int a, int b) {
            return a + b;
        }

        public double add(double a, double b) {
            return a + b;
        }

        public int add(int a, int b, int c) {
            return a + b + c;
        }
    }

    // Runtime Polymorphism: Method Overriding
    // Base class Animal
    static class Animal {
        public void sound() {
            System.out.println("Animal makes a sound");
        }
    }

    // Subclass Dog overrides sound()
    static class Dog extends Animal {
        @Override
        public void sound() {
            System.out.println("Dog barks");
        }
    }

    // Subclass Cat overrides sound()
    static class Cat extends Animal {
        @Override
        public void sound() {
            System.out.println("Cat meows");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Compile-time Polymorphism: Method Overloading ===\n");

        Calculator calc = new Calculator();
        System.out.println("add(int, int): " + calc.add(5, 10));
        System.out.println("add(double, double): " + calc.add(5.5, 10.5));
        System.out.println("add(int, int, int): " + calc.add(1, 2, 3));
        System.out.println();

        System.out.println("=== Runtime Polymorphism: Method Overriding ===\n");

        // Animal references pointing to different objects
        Animal myAnimal = new Animal();
        Animal myDog = new Dog();
        Animal myCat = new Cat();

        myAnimal.sound(); // Calls Animal's sound
        myDog.sound();    // Calls Dog's overridden sound
        myCat.sound();    // Calls Cat's overridden sound

        System.out.println();

        // Array of Animal references with different subclasses
        Animal[] animals = {new Dog(), new Cat(), new Animal()};
        for (Animal animal : animals) {
            animal.sound(); // JVM decides which sound() to call at runtime
        }
    }
}