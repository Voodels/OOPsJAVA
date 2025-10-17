# Inheritance

## Theory

Inheritance is a mechanism where a new class (subclass/child) acquires properties and behaviors from an existing class (superclass/parent). It promotes code reusability and establishes an "is-a" relationship.

### Key Points:
- **Superclass**: The parent class.
- **Subclass**: The child class that inherits.
- **extends** keyword: Used to inherit.
- **Method Overriding**: Subclass can provide specific implementation of superclass methods.
- **super** keyword: Refers to superclass members.

### Types of Inheritance:
1. **Single**: One subclass from one superclass.
2. **Multilevel**: Subclass from another subclass.
3. **Hierarchical**: Multiple subclasses from one superclass.
4. **Multiple**: One subclass from multiple superclasses (not supported in Java, use interfaces).

### Limitations:
- Tight coupling.
- Can lead to complex hierarchies.
- Not suitable for all relationships.

## Code Examples
See `InheritanceExample.java` for a practical implementation with Animal superclass and Dog/Cat subclasses.

## Real-Life Applications
- **Vehicle Hierarchy**: Car extends Vehicle.
- **Employee Types**: Manager extends Employee.
- **Shapes**: Circle extends Shape.

## Interview Q&A

1. **What is Inheritance?**
   - Mechanism for a class to inherit properties from another.

2. **Types of Inheritance in Java?**
   - Single, Multilevel, Hierarchical (Multiple via interfaces).

3. **What is method overriding?**
   - Providing specific implementation in subclass.

4. **What is super keyword?**
   - Refers to superclass instance.

5. **Limitations of Inheritance?**
   - Tight coupling, complexity, not for composition.

6. **Why use Inheritance?**
   - Code reusability, polymorphism.

7. **Can a class inherit multiple classes?**
   - No, but can implement multiple interfaces.

---
**Navigate**  
[◀ Previous](../OOPS_03_Encapsulation/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_05_TypesOfConstructors/README.md)