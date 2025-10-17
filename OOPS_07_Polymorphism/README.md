# Polymorphism in Java

## Theory

Polymorphism is the ability of an object to take on many forms. In Java, it allows methods to do different things based on the object that it is acting upon. There are two types:

### 1. Compile-time Polymorphism (Method Overloading)
- Occurs at compile time.
- Multiple methods with the same name but different parameters (type, number, or order).
- Resolved by the compiler based on method signature.

### 2. Runtime Polymorphism (Method Overriding)
- Occurs at runtime.
- Subclass provides a specific implementation of a method already defined in its superclass.
- Achieved through inheritance and method overriding.
- Resolved by JVM based on the actual object type.

### Key Points
- Overloading: Same class, different signatures.
- Overriding: Different classes (inheritance), same signature.
- Polymorphism enables code reusability and flexibility.

## Code Examples

See `PolymorphismExample.java` for demonstrations of both types.

## Real-Life Applications

- **Method Overloading**: Calculator class with `add(int, int)`, `add(double, double)`, `add(int, int, int)`.
- **Method Overriding**: Shape hierarchy where `draw()` behaves differently for Circle, Rectangle, etc.
- **Payment Systems**: `processPayment()` overridden in CreditCard, DebitCard, PayPal classes.
- **GUI Frameworks**: Event handling where `actionPerformed()` is overridden for different buttons.

## Interview Q&A

### Q1: What is polymorphism in Java?
A: The ability of a method to behave differently based on the object calling it.

### Q2: Difference between overloading and overriding?
A: Overloading: Same method name, different parameters, same class. Overriding: Same method name and parameters, different classes (inheritance).

### Q3: Can we overload main method?
A: Yes, but JVM calls the standard `public static void main(String[] args)`.

### Q4: Can we override static methods?
A: No, static methods belong to the class, not instances.

### Q5: What is dynamic method dispatch?
A: The mechanism by which a call to an overridden method is resolved at runtime.

### Q6: Can we override private methods?
A: No, private methods are not inherited.

### Q7: What is the use of @Override annotation?
A: To ensure the method is actually overriding a superclass method; compiler checks it.

---
**Navigate**  
[◀ Previous](../OOPS_06_AccessModifiers/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_08_Abstraction/README.md)