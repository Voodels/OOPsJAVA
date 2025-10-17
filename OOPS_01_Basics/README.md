# Basics of OOPs

## Theory

Object-Oriented Programming (OOPs) is a programming paradigm that revolves around the concept of "OBJECTS". Objects are real-world instances of entities like classes, containing characteristics (data) and behaviors (methods).

- **Class**: Blueprint or template for objects.
- **Object**: Instance of a class.

OOPs helps in modeling real-world entities, making code more manageable, readable, and reusable.

### Need for OOPs
- Improves code readability and maintainability.
- Allows handling complex software easily.
- Promotes code reuse.
- Better data security through encapsulation.

### Major OOP Languages
- Java, C++, Python, C#, PHP, etc.

### Programming Paradigms
- **Imperative**: Procedural, Object-Oriented, Parallel.
- **Declarative**: Logical, Functional, Database.

### Structured Programming
- Uses block structures, if/then/else, while/for, subroutines.
- Precursor to OOPs.

### Main Features of OOPs (4 Pillars)
1. **Encapsulation**: Bundling data and methods.
2. **Inheritance**: Acquiring properties from parent class.
3. **Polymorphism**: Many forms (overloading/overriding).
4. **Abstraction**: Hiding implementation details.

## Code Examples

### Simple Class and Object in Java

```java
// Defining a class
class Car {
    // Characteristics (data)
    String color;
    String model;

    // Behavior (method)
    void start() {
        System.out.println("Car started");
    }
}

public class Main {
    public static void main(String[] args) {
        // Creating an object
        Car myCar = new Car();
        myCar.color = "Red";
        myCar.model = "Toyota";
        myCar.start();  // Output: Car started
    }
}
```

Create a file `CarExample.java` with the above code.

## Real-Life Applications
- **Banking System**: Classes like Account, Customer with methods like deposit, withdraw.
- **E-commerce**: Classes like Product, Cart, Order.
- **Gaming**: Classes like Player, Enemy with behaviors like move, attack.

## Interview Q&A

1. **What is the need for OOPs?**
   - Improves readability, maintainability, reusability, and handles complexity.

2. **What are some major Object Oriented Programming languages?**
   - Java, C++, Python, C#, PHP.

3. **What are some other programming paradigms?**
   - Imperative (Procedural, OOP, Parallel), Declarative (Logical, Functional, Database).

4. **What is meant by Structured Programming?**
   - Programming with well-structured control flow using blocks, loops, subroutines.

5. **What are the main features of OOPs?**
   - Inheritance, Encapsulation, Polymorphism, Data Abstraction.

6. **What are some advantages of using OOPs?**
   - Code reusability, maintainability, security, handles complexity.

7. **Why is OOPs so popular?**
   - Makes complex code manageable, promotes reusability and abstraction.

8. **What is meant by the term OOPs?**
   - Object-Oriented Programming, paradigm using objects with data and behavior.

---
**Navigate**  
[🏠 Index](../index.md) · [Next ▶](../OOPS_02_ClassesAndObjects/README.md)