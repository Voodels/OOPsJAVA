public class AbstractionExample {

    // Why static classes? Inner classes are non-static by default and need an outer instance.
    // Making them static allows direct use in the static main method without errors.
    // In real apps, these might be separate files, but static keeps the demo simple.

    // Abstract Class Example: Shows partial abstraction with concrete and abstract methods.
    abstract static class Shape {
        protected String color;

        public Shape(String color) {
            this.color = color;
        }

        // Abstract method: Subclasses must implement this (hides "how" to calculate area).
        abstract double area();

        // Concrete method: Shared implementation across subclasses.
        public void displayColor() {
            System.out.println("Color: " + color);
        }
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(String color, double radius) {
            super(color);
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private double width, height;

        public Rectangle(String color, double width, double height) {
            super(color);
            this.width = width;
            this.height = height;
        }

        @Override
        double area() {
            return width * height;
        }
    }

    // Interface Example: Shows full abstraction (pre-Java 8) with contracts.
    // Why implement interfaces? Defines "what" to do (e.g., sound()), not "how".
    // Allows polymorphism and multiple inheritance; classes provide their own implementations.
    interface Animal {
        void sound(); // Abstract method: Must be implemented by classes.
        default void sleep() { // Default method: Optional to override, provides shared behavior.
            System.out.println("Animal is sleeping");
        }
    }

    static class Dog implements Animal {
        @Override
        public void sound() {
            System.out.println("Dog barks");
        }
    }

    static class Cat implements Animal {
        @Override
        public void sound() {
            System.out.println("Cat meows");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Abstract Class Example ===\n");

        Shape circle = new Circle("Red", 5.0);
        circle.displayColor();
        System.out.println("Circle Area: " + circle.area());

        Shape rectangle = new Rectangle("Blue", 4.0, 6.0);
        rectangle.displayColor();
        System.out.println("Rectangle Area: " + rectangle.area());

        System.out.println("\n=== Interface Example ===\n");

        Animal dog = new Dog();
        dog.sound();
        dog.sleep(); // Default method

        Animal cat = new Cat();
        cat.sound();
        cat.sleep();
    }
}