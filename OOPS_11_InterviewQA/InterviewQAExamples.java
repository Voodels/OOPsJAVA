public class InterviewQAExamples {

    // Q1: Encapsulation
    static class BankAccount {
        private double balance;

        BankAccount(double initial) {
            this.balance = initial;
        }

        public void deposit(double amount) {
            if (amount > 0) balance += amount;
        }

        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) balance -= amount;
        }

        public double getBalance() {
            return balance;
        }
    }

    // Q2: Overloading and Overriding
    static class Calculator {
        // Overloading
        int add(int a, int b) { return a + b; }
        double add(double a, double b) { return a + b; }
    }

    static class Animal {
        void sound() { System.out.println("Animal sound"); }
    }

    static class Dog extends Animal {
        // Overriding
        @Override
        void sound() { System.out.println("Dog barks"); }
    }

    // Q3: Abstraction
    abstract static class Shape {
        abstract double area();
    }

    static class Circle extends Shape {
        double radius;
        Circle(double r) { radius = r; }
        double area() { return Math.PI * radius * radius; }
    }

    // Q4: Singleton
    static class Singleton {
        private static Singleton instance;
        private Singleton() {}
        public static Singleton getInstance() {
            if (instance == null) instance = new Singleton();
            return instance;
        }
    }

    // Q5: Inheritance
    static class Vehicle {
        void start() { System.out.println("Vehicle starting"); }
    }

    static class Car extends Vehicle {
        void drive() { System.out.println("Car driving"); }
    }

    // Q7: Interfaces
    interface Drivable {
        void drive();
    }

    static class Bike implements Drivable {
        public void drive() { System.out.println("Bike driving"); }
    }

    // Q8: equals and hashCode
    static class Student {
        String name; int id;
        Student(String n, int i) { name = n; id = i; }
        @Override public boolean equals(Object o) {
            if (o instanceof Student) {
                Student s = (Student) o;
                return id == s.id && name.equals(s.name);
            }
            return false;
        }
        @Override public int hashCode() { return id + name.hashCode(); }
    }

    // Q11: Shallow vs Deep Copy
    static class Address {
        String city;
        Address(String city) { this.city = city; }
    }

    static class PersonCopy implements Cloneable {
        String name;
        Address addr;

        PersonCopy(String name, String city) {
            this.name = name;
            this.addr = new Address(city);
        }

        @Override
        protected Object clone() throws CloneNotSupportedException {
            return super.clone(); // Shallow copy
        }

        PersonCopy deepClone() {
            return new PersonCopy(name, addr.city); // Deep copy
        }
    }

    // Q12: Composition vs Inheritance
    static class Engine {
        void start() { System.out.println("Engine started"); }
    }

    static class VehicleComp {
        void start() { System.out.println("Vehicle starting"); }
    }

    static class CarComp {
        Engine engine = new Engine(); // Composition
        void drive() { engine.start(); System.out.println("Car driving"); }
    }

    static class CarInherit extends VehicleComp { // Inheritance
        void drive() { start(); System.out.println("Car driving"); }
    }

    public static void main(String[] args) {
        System.out.println("=== Q1: Encapsulation ===");
        BankAccount acc = new BankAccount(100);
        acc.deposit(50);
        acc.withdraw(30);
        System.out.println("Balance: " + acc.getBalance());

        System.out.println("\n=== Q2: Overloading ===");
        Calculator calc = new Calculator();
        System.out.println("Int add: " + calc.add(5, 10));
        System.out.println("Double add: " + calc.add(5.5, 10.5));

        System.out.println("\n=== Q2: Overriding ===");
        Animal a = new Dog();
        a.sound(); // Polymorphism

        System.out.println("\n=== Q3: Abstraction ===");
        Shape s = new Circle(5);
        System.out.println("Area: " + s.area());

        System.out.println("\n=== Q4: Singleton ===");
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println("Same instance: " + (s1 == s2));

        System.out.println("\n=== Q5: Inheritance ===");
        Car car = new Car();
        car.start();
        car.drive();

        System.out.println("\n=== Q7: Interfaces ===");
        Drivable bike = new Bike();
        bike.drive();

        System.out.println("\n=== Q8: equals and hashCode ===");
        Student sObj = new Student("Bob", 1);
        Student sObj2 = new Student("Bob", 1);
        System.out.println("Equals: " + sObj.equals(sObj2));

        System.out.println("\n=== Q11: Shallow vs Deep Copy ===");
        try {
            PersonCopy p1 = new PersonCopy("Alice", "NYC");
            PersonCopy p2 = (PersonCopy) p1.clone(); // Shallow
            PersonCopy p3 = p1.deepClone(); // Deep

            p2.addr.city = "LA"; // Affects p1
            System.out.println("Original after shallow change: " + p1.addr.city);
            System.out.println("Shallow copy: " + p2.addr.city);

            p3.addr.city = "SF"; // Doesn't affect p1
            System.out.println("Original after deep change: " + p1.addr.city);
            System.out.println("Deep copy: " + p3.addr.city);
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }

        System.out.println("\n=== Q12: Composition vs Inheritance ===");
        System.out.println("Composition:");
        CarComp carComp = new CarComp();
        carComp.drive();

        System.out.println("Inheritance:");
        CarInherit carInherit = new CarInherit();
        carInherit.drive();
    }
}