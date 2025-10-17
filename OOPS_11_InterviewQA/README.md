# OOPS_11: Interview Q&A with Code Solutions

## Popular OOPs Interview Questions

### Q1: Explain Encapsulation with Code
**A:** Hiding data and providing access via methods.

```java
class BankAccount {
    private double balance;
    public void deposit(double amount) { balance += amount; }
    public double getBalance() { return balance; }
}
```

### Q2: Difference between Overloading and Overriding
**A:** Overloading: Same method name, different parameters (compile-time). Overriding: Same signature, different classes (runtime).

```java
// Overloading
class Calculator {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
}

// Overriding
class Animal { void sound() { System.out.println("Sound"); } }
class Dog extends Animal { void sound() { System.out.println("Bark"); } }
```

### Q3: What is Abstraction?
**A:** Hiding implementation details.

```java
abstract class Shape { abstract double area(); }
class Circle extends Shape { double area() { return Math.PI * r * r; } }
```

### Q4: Implement Singleton Pattern
**A:** Only one instance.

```java
class Singleton {
    private static Singleton instance;
    private Singleton() {}
    public static Singleton getInstance() {
        if (instance == null) instance = new Singleton();
        return instance;
    }
}
```

### Q5: Explain Inheritance with Code
**A:** Subclass inherits from superclass.

```java
class Vehicle { void start() { System.out.println("Starting"); } }
class Car extends Vehicle { void drive() { System.out.println("Driving"); } }
```

### Q6: What is Polymorphism?
**A:** Many forms; method overriding/overloading.

```java
// Runtime Polymorphism
Vehicle v = new Car();
v.start(); // Calls Car's start if overridden
```

### Q7: Why use Interfaces?
**A:** Multiple inheritance, contracts.

```java
interface Drivable { void drive(); }
class Car implements Drivable { public void drive() { /* code */ } }
```

### Q8: Override equals and hashCode
**A:** For proper object comparison.

```java
class Person {
    String name;
    @Override public boolean equals(Object o) {
        if (o instanceof Person) return name.equals(((Person)o).name);
        return false;
    }
    @Override public int hashCode() { return name.hashCode(); }
}
```

### Q9: What is the Diamond Problem?
**A:** Ambiguity in multiple inheritance; Java avoids via interfaces.

### Q10: Final vs Finally vs Finalize
**A:** Final: constant; Finally: exception handling; Finalize: cleanup.

### Q11: Shallow Copy vs Deep Copy?
**A:** Shallow: Copies references (shared state); Deep: Copies all objects recursively (independent).

```java
class Address { String city; }
class Person implements Cloneable {
    String name; Address addr;
    @Override protected Object clone() throws CloneNotSupportedException { return super.clone(); } // Shallow
    Person deepClone() { return new Person(name, new Address(addr.city)); } // Deep
}
```

### Q12: Why Composition over Inheritance?
**A:** Composition is flexible, reduces coupling, avoids inheritance issues like tight coupling or diamond problem. Use inheritance for "is-a", composition for "has-a".

```java
// Composition
class Car { Engine engine = new Engine(); void drive() { engine.start(); } }

// Inheritance
class Car extends Vehicle { } // Less flexible
```

---
**Navigate**  
[◀ Previous](../OOPS_10_AdvancedTopics/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_12_CodingProblems/README.md)