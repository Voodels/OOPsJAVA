public class CodingProblems {

    // Problem 1: Bank Account
    static class BankAccount {
        private double balance;
        public BankAccount(double initial) { balance = initial; }
        public void deposit(double amt) { if (amt > 0) balance += amt; }
        public void withdraw(double amt) { if (amt > 0 && amt <= balance) balance -= amt; }
        public double getBalance() { return balance; }
    }

    // Problem 2: Shape Hierarchy
    abstract static class Shape { abstract double area(); }
    static class Circle extends Shape {
        double r; Circle(double r) { this.r = r; }
        double area() { return Math.PI * r * r; }
    }
    static class Rectangle extends Shape {
        double w, h; Rectangle(double w, double h) { this.w = w; this.h = h; }
        double area() { return w * h; }
    }

    // Problem 3: Employee Inheritance
    static class Employee {
        String name; double salary;
        Employee(String n, double s) { name = n; salary = s; }
    }
    static class Manager extends Employee {
        double bonus;
        Manager(String n, double s, double b) { super(n, s); bonus = b; }
        double getTotal() { return salary + bonus; }
    }

    // Problem 4: Vehicle Interface
    interface Vehicle { void start(); }
    static class Car implements Vehicle {
        public void start() { System.out.println("Car starting"); }
    }
    static class Bike implements Vehicle {
        public void start() { System.out.println("Bike starting"); }
    }

    // Problem 5: Singleton Logger
    static class Logger {
        private static Logger instance;
        private Logger() {}
        public static Logger getInstance() {
            if (instance == null) instance = new Logger();
            return instance;
        }
        public void log(String msg) { System.out.println("Log: " + msg); }
    }

    // Problem 6: Custom equals for Student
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

    // Problem 7: Composition
    static class Engine { void start() { System.out.println("Engine started"); } }
    static class CarComp { Engine engine = new Engine(); void drive() { engine.start(); System.out.println("Driving"); } }

    // Problem 8: Abstract Factory
    abstract static class ShapeAbs { abstract void draw(); }
    static class CircleAbs extends ShapeAbs { void draw() { System.out.println("Drawing circle"); } }
    static class ShapeFactory { static ShapeAbs getShape(String type) { if ("circle".equals(type)) return new CircleAbs(); return null; } }

    public static void main(String[] args) {
        System.out.println("=== Problem 1: Bank Account ===");
        BankAccount acc = new BankAccount(100);
        acc.deposit(50);
        acc.withdraw(30);
        System.out.println("Balance: " + acc.getBalance());

        System.out.println("\n=== Problem 2: Shape Hierarchy ===");
        Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);
        System.out.println("Circle area: " + c.area());
        System.out.println("Rectangle area: " + r.area());

        System.out.println("\n=== Problem 3: Employee Inheritance ===");
        Manager mgr = new Manager("Alice", 50000, 10000);
        System.out.println("Total salary: " + mgr.getTotal());

        System.out.println("\n=== Problem 4: Vehicle Interface ===");
        Vehicle car = new Car();
        Vehicle bike = new Bike();
        car.start();
        bike.start();

        System.out.println("\n=== Problem 5: Singleton Logger ===");
        Logger logger = Logger.getInstance();
        logger.log("Test message");

        System.out.println("\n=== Problem 6: Custom equals ===");
        Student s1 = new Student("Bob", 1);
        Student s2 = new Student("Bob", 1);
        System.out.println("Equals: " + s1.equals(s2));

        System.out.println("\n=== Problem 7: Composition ===");
        CarComp carComp = new CarComp();
        carComp.drive();

        System.out.println("\n=== Problem 8: Abstract Factory ===");
        ShapeAbs shape = ShapeFactory.getShape("circle");
        if (shape != null) shape.draw();
    }
}