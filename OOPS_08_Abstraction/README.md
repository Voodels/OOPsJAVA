# Abstraction in Java

## Theory

Abstraction is the process of hiding implementation details and showing only the essential features. In Java, it's achieved through abstract classes and interfaces.

### 1. Abstract Classes
- Declared with `abstract` keyword.
- Can have abstract methods (no body) and concrete methods.
- Cannot be instantiated directly.
- Subclasses must implement abstract methods or be abstract themselves.
- Can have constructors, fields, and static methods.

### 2. Interfaces
- Declared with `interface` keyword.
- All methods are abstract by default (until Java 8, which added default/static methods).
- Classes implement interfaces using `implements`.
- Support multiple inheritance (a class can implement multiple interfaces).
- Cannot have constructors or instance fields (only constants).

### Key Differences
- Abstract class: Partial abstraction, can have implemented methods.
- Interface: Full abstraction, all methods abstract (pre-Java 8).
- Use abstract class for "is-a" relationships, interface for "can-do" behaviors.

## Code Examples

See `AbstractionExample.java` for abstract classes and interfaces.

## Real-Life Applications

- **Abstract Classes**: Shape hierarchy (Circle, Rectangle extend Shape, implement area()).
- **Interfaces**: Payment systems (CreditCard, PayPal implement Payment interface with pay()).
- **Vehicles**: Abstract Vehicle class with start(), concrete Car/Bike; Drivable interface for drive().

## Interview Q&A

### Q1: What is abstraction in Java?
A: Hiding implementation details and exposing only necessary functionality.

### Q2: Can we instantiate an abstract class?
A: No, abstract classes cannot be instantiated.

### Q3: Difference between abstract class and interface?
A: Abstract class can have concrete methods and fields; interface has only abstract methods (pre-Java 8). Classes extend abstract classes, implement interfaces.

### Q4: Can an abstract class have a constructor?
A: Yes, to initialize fields, called when subclass is instantiated.

### Q5: Can a class implement multiple interfaces?
A: Yes, but extend only one class.

### Q6: When to use abstract class vs interface?
A: Abstract class for shared code and state; interface for contracts without implementation.

### Q7: Can interfaces have static methods?
A: Yes, since Java 8.

---
**Navigate**  
[◀ Previous](../OOPS_07_Polymorphism/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_09_InheritanceTypes/README.md)