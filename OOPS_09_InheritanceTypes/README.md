# Types of Inheritance in Java

## Theory

Inheritance allows a class to inherit properties and methods from another class. Java supports several types, but multiple inheritance for classes is avoided due to the diamond problem.

### 1. Single Inheritance
- One subclass inherits from one superclass.
- Simplest form: A -> B.

### 2. Multilevel Inheritance
- A chain of inheritance: A -> B -> C.
- Each class inherits from the one above it.

### 3. Hierarchical Inheritance
- One superclass with multiple subclasses: A -> B, A -> C, A -> D.
- Common in frameworks.

### 4. Multiple Inheritance (via Interfaces)
- A class implements multiple interfaces: A implements B, C.
- Java doesn't support multiple class inheritance to avoid the diamond problem.

### The Diamond Problem
- Occurs in languages allowing multiple inheritance (e.g., C++).
- If class D inherits from B and C, both inheriting from A, and A has a method, which version does D use?
- Java avoids this by using interfaces (no implementation conflicts) and single class inheritance.

### Why Java Avoids Multiple Class Inheritance
- Prevents ambiguity and complexity.
- Use interfaces for multiple behaviors.

## Code Examples

See `InheritanceTypesExample.java` for all types and diamond problem simulation.

## Real-Life Applications

- **Single**: Employee extends Person.
- **Multilevel**: Grandparent -> Parent -> Child.
- **Hierarchical**: Animal -> Dog, Animal -> Cat.
- **Multiple (Interfaces)**: Car implements Drivable, Maintainable.

## Interview Q&A

### Q1: What are the types of inheritance in Java?
A: Single, multilevel, hierarchical, and multiple (via interfaces).

### Q2: Why doesn't Java support multiple inheritance for classes?
A: To avoid the diamond problem, which causes ambiguity in method resolution.

### Q3: What is the diamond problem?
A: Ambiguity when a class inherits from two classes that share a common ancestor, leading to conflicts in method calls.

### Q4: How does Java handle multiple inheritance?
A: Through interfaces, where a class can implement multiple interfaces without inheriting conflicting implementations.

### Q5: Can interfaces cause diamond problem?
A: No, because interfaces have no implementations; classes provide their own.

### Q6: Difference between extends and implements?
A: extends for classes (single inheritance), implements for interfaces (multiple allowed).

### Q7: Is multilevel inheritance allowed in Java?
A: Yes, as long as it's a linear chain.

---
**Navigate**  
[◀ Previous](../OOPS_08_Abstraction/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_10_AdvancedTopics/README.md)