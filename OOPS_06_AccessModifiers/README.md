# Access Modifiers in Java

## Theory

Access modifiers control the visibility and accessibility of classes, methods, and fields. They are crucial for encapsulation and security in OOPs.

### Types:
- **Public**: Accessible from anywhere (any class, package).
- **Private**: Accessible only within the same class.
- **Protected**: Accessible within the same class, package, and subclasses (even in different packages).
- **Default (no modifier)**: Accessible within the same package.

## Examples

See `AccessModifiersExample.java` for a complete demonstration.

### Public Example
```java
public class Car {
    public String model;  // Accessible everywhere
    public void start() { System.out.println("Car started"); }
}
```

### Private Example
```java
class BankAccount {
    private double balance;  // Only accessible in BankAccount
    public void deposit(double amount) { balance += amount; }
}
```

### Protected Example
```java
class Vehicle {
    protected int speed;  // Accessible in Vehicle, same package, and subclasses
}

class Car extends Vehicle {
    void accelerate() { speed += 10; }  // Can access protected speed
}
```

### Default Example
```java
class Animal {
    void eat() { System.out.println("Eating"); }  // Accessible in same package
}
```

## Why Use Them?
- **Public**: For APIs or shared functionality.
- **Private**: For internal data, hiding implementation.
- **Protected**: For inheritance hierarchies.
- **Default**: For package-level utilities.

## Interview Q&A
1. **What are access modifiers?** Keywords controlling access to class members.
2. **Difference between private and protected?** Private: only class; Protected: class, package, subclasses.
3. **When to use public?** When exposing APIs.
4. **Default access?** Package-private, no keyword needed.

---
**Navigate**  
[◀ Previous](../OOPS_05_TypesOfConstructors/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_07_Polymorphism/README.md)