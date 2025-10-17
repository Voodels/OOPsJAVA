# Types of Constructors in Java

## Theory

In Java, constructors are special methods used to initialize objects. They have the same name as the class and no return type. There are several types of constructors:

### 1. Default Constructor
- A constructor with no parameters.
- If no constructor is defined, Java provides a default one.
- Initializes fields to default values (0 for numbers, null for objects, false for booleans).

### 2. Parameterized Constructor
- Takes parameters to initialize object fields with specific values.
- Allows customization during object creation.

### 3. Copy Constructor
- Creates a new object as a copy of an existing object.
- Java doesn't have a built-in copy constructor like C++, but we can implement one.
- Useful for deep or shallow copying.

### 4. Constructor Overloading
- Having multiple constructors with different parameter lists.
- Allows flexibility in object creation.

### Additional Notes
- Constructors can be private (for singletons or utility classes).
- Cannot be inherited or overridden, but can call parent constructors using `super()`.

## Code Examples

See `ConstructorTypesExample.java` for implementations of all types.

## Real-Life Applications

- **Default Constructor**: Used in simple classes where default initialization suffices, e.g., a basic Point class with (0,0).
- **Parameterized Constructor**: Common in entity classes, e.g., creating a User with name and email.
- **Copy Constructor**: Useful in collections or when cloning objects, e.g., copying a configuration object.
- **Overloading**: Provides multiple ways to create objects, e.g., a Date class with different input formats.

## Interview Q&A

### Q1: What is a constructor in Java?
A: A special method that initializes objects when they are created.

### Q2: Can constructors be overloaded?
A: Yes, by having multiple constructors with different parameter lists.

### Q3: What happens if you don't define a constructor?
A: Java provides a default no-argument constructor.

### Q4: Can constructors be private?
A: Yes, used in singletons to prevent external instantiation.

### Q5: Difference between constructor and method?
A: Constructors initialize objects and have no return type; methods perform operations and have return types.

### Q6: What is a copy constructor?
A: A constructor that creates a copy of an existing object. Not native in Java but can be implemented.

### Q7: Can constructors throw exceptions?
A: Yes, they can declare and throw checked/unchecked exceptions.

---
**Navigate**  
[◀ Previous](../OOPS_04_Inheritance/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_06_AccessModifiers/README.md)