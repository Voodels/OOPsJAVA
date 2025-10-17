# OOPS_10: Advanced Topics in Java

## Theory

Advanced OOPs concepts build on basics for robust, efficient code.

### 1. Final Keyword
- **Classes**: Cannot be subclassed (e.g., `final class MathUtils`).
- **Methods**: Cannot be overridden.
- **Variables**: Constants (value set once).

### 2. Static Keyword
- **Variables**: Shared across instances (class-level).
- **Methods**: Called without object; cannot access instance variables.
- **Blocks**: Executed once when class loads.

### 3. Inner Classes
- **Nested Classes**: Defined inside another class.
- **Types**: Static nested, inner (non-static), local, anonymous.
- **Uses**: Encapsulation, event handling.

### 4. Object Class Methods
- `toString()`: String representation.
- `equals()`: Object comparison.
- `hashCode()`: Hash value for collections.
- `clone()`: Shallow copy.
- `finalize()`: Cleanup (deprecated).

### 5. Wrapper Classes
- Primitives to objects (e.g., `int` to `Integer`).
- Autoboxing/unboxing.

### 6. Shallow Copy vs Deep Copy
- **Shallow Copy**: Copies object references; changes to nested objects affect both (e.g., `clone()` method).
- **Deep Copy**: Copies all nested objects recursively; independent copies.
- **When to Use**: Shallow for performance/simple objects; deep for complex objects to avoid shared state.

### 7. Composition vs Inheritance
- **Inheritance**: "Is-a" relationship (e.g., Car is a Vehicle); tight coupling, can lead to fragile hierarchies.
- **Composition**: "Has-a" relationship (e.g., Car has an Engine); flexible, promotes reusability, easier to test/change.
- **Why Composition Over Inheritance?**: Reduces coupling, avoids diamond problem, follows "favor composition" principle for better design.

## Code Examples

See `AdvancedTopicsExample.java` for demonstrations.

## Real-Life Applications

- **Final**: Immutable classes like `String`.
- **Static**: Utility methods in `Math` or `Collections`.
- **Inner Classes**: GUI listeners.
- **Object Methods**: Custom equals/hashCode for sets/maps.
- **Shallow/Deep Copy**: Cloning configs (shallow) vs full data structures (deep).
- **Composition**: Car with Engine (flexible upgrades) vs inheriting Vehicle (rigid).

## Interview Q&A

### Q1: Difference between final, finally, finalize?
A: final: constant/modifier; finally: exception block; finalize: cleanup method.

### Q2: When to use static?
A: For shared data/methods, no instance needed.

### Q3: Why override equals and hashCode?
A: For proper object comparison in collections.

### Q4: What is autoboxing?
A: Automatic primitive to wrapper conversion.

### Q5: Can static methods be overridden?
A: No, they belong to class, not instance.

### Q6: Shallow copy vs deep copy?
A: Shallow: References copied; Deep: All objects copied recursively.

### Q7: Why composition over inheritance?
A: Composition is more flexible, reduces coupling, avoids inheritance pitfalls like the diamond problem.

---
**Navigate**  
[◀ Previous](../OOPS_09_InheritanceTypes/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_11_InterviewQA/README.md)

---
**Navigate**  
[◀ Previous](../OOPS_09_InheritanceTypes/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_11_InterviewQA/README.md)