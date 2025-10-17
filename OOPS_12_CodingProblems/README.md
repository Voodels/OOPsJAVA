# OOPS_12: Coding Problems

Practice problems to build intuition on OOPs concepts.

## Problem 1: Bank Account with Encapsulation
Create a `BankAccount` class with private balance, deposit/withdraw methods, and validation.

**Solution:**
```java
class BankAccount {
    private double balance;
    public BankAccount(double initial) { balance = initial; }
    public void deposit(double amt) { if (amt > 0) balance += amt; }
    public void withdraw(double amt) { if (amt > 0 && amt <= balance) balance -= amt; }
    public double getBalance() { return balance; }
}
```

## Problem 2: Shape Hierarchy with Polymorphism
Create `Shape` abstract class, `Circle` and `Rectangle` subclasses with `area()` method.

**Solution:**
```java
abstract class Shape { abstract double area(); }
class Circle extends Shape { double r; Circle(double r) { this.r = r; } double area() { return Math.PI * r * r; } }
class Rectangle extends Shape { double w, h; Rectangle(double w, double h) { this.w = w; this.h = h; } double area() { return w * h; } }
```

## Problem 3: Employee Inheritance
Create `Employee` class, `Manager` subclass with bonus.

**Solution:**
```java
class Employee { String name; double salary; Employee(String n, double s) { name = n; salary = s; } }
class Manager extends Employee { double bonus; Manager(String n, double s, double b) { super(n, s); bonus = b; } double getTotal() { return salary + bonus; } }
```

## Problem 4: Interface for Vehicles
Create `Vehicle` interface with `start()`, `Car` and `Bike` implementations.

**Solution:**
```java
interface Vehicle { void start(); }
class Car implements Vehicle { public void start() { System.out.println("Car starting"); } }
class Bike implements Vehicle { public void start() { System.out.println("Bike starting"); } }
```

## Problem 5: Singleton Logger
Implement a singleton `Logger` class.

**Solution:**
```java
class Logger {
    private static Logger instance;
    private Logger() {}
    public static Logger getInstance() { if (instance == null) instance = new Logger(); return instance; }
    public void log(String msg) { System.out.println("Log: " + msg); }
}
```

## Problem 6: Custom equals for Student
Override `equals` and `hashCode` for `Student` class.

**Solution:**
```java
class Student {
    String name; int id;
    Student(String n, int i) { name = n; id = i; }
    @Override public boolean equals(Object o) { if (o instanceof Student) { Student s = (Student) o; return id == s.id && name.equals(s.name); } return false; }
    @Override public int hashCode() { return id + name.hashCode(); }
}
```

## Problem 7: Composition vs Inheritance
Create `Engine` class, `Car` has `Engine` (composition).

**Solution:**
```java
class Engine { void start() { System.out.println("Engine started"); } }
class Car { Engine engine = new Engine(); void drive() { engine.start(); System.out.println("Driving"); } }
```

## Problem 8: Abstract Factory Pattern
Simple factory for shapes.

**Solution:**
```java
abstract class Shape { abstract void draw(); }
class Circle extends Shape { void draw() { System.out.println("Drawing circle"); } }
class ShapeFactory { static Shape getShape(String type) { if ("circle".equals(type)) return new Circle(); return null; } }
```

---
**Navigate**  
[◀ Previous](../OOPS_11_InterviewQA/README.md) · [🏠 Index](../index.md)