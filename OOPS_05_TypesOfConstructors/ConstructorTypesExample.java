public class ConstructorTypesExample {

    // Class to demonstrate constructors
    static class Person {
        private String name;
        private int age;

        // 1. Default Constructor
        public Person() {
            this.name = "Unknown";
            this.age = 0;
            System.out.println("Default constructor called");
        }

        // 2. Parameterized Constructor
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
            System.out.println("Parameterized constructor called for " + name);
        }

        // 3. Copy Constructor
        public Person(Person other) {
            this.name = other.name;
            this.age = other.age;
            System.out.println("Copy constructor called, copying " + other.name);
        }

        // 4. Overloaded Constructor (another parameterized)
        public Person(String name) {
            this.name = name;
            this.age = 18; // default age
            System.out.println("Overloaded constructor called for " + name + " with default age");
        }

        // Method to display info
        public void display() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Demonstrating Types of Constructors ===\n");

        // Default Constructor
        System.out.println("1. Default Constructor:");
        Person p1 = new Person();
        p1.display();
        System.out.println();

        // Parameterized Constructor
        System.out.println("2. Parameterized Constructor:");
        Person p2 = new Person("Alice", 25);
        p2.display();
        System.out.println();

        // Copy Constructor
        System.out.println("3. Copy Constructor:");
        Person p3 = new Person(p2);
        p3.display();
        System.out.println();

        // Overloaded Constructor
        System.out.println("4. Constructor Overloading:");
        Person p4 = new Person("Bob");
        p4.display();
        System.out.println();
    }
}