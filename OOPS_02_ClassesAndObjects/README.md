# Classes and Objects

## Theory

- **Class**: A blueprint or template that defines the structure (data members) and behavior (methods) of objects. It doesn't occupy memory.
- **Object**: An instance of a class. It occupies memory and has actual values for the data members.

### Key Points:
- Classes are declared using the `class` keyword.
- Objects are created using the `new` keyword.
- Multiple objects can be created from one class.
- Objects have state (data), behavior (methods), and identity.

### Memory:
- Classes: No memory allocation.
- Objects: Memory allocated on heap.

### Ways to Create Objects:
1. Using `new` keyword.
2. Using `newInstance()` method.
3. Using `clone()` method.
4. Using deserialization.
5. Using `newInstance()` of Constructor class.

## Code Examples
See `Human.java` for a practical implementation that creates multiple person objects, updates their state, and calls instance methods.

## Real-Life Applications
- **Library System**: Class `Book` with objects like specific books.
- **Employee Management**: Class `Employee` with objects for each employee.
- **Vehicle Registration**: Class `Vehicle` with objects for cars, bikes, etc.

## Interview Q&A

1. **What is a class?**
   - A blueprint for objects, containing data members and methods.

2. **What is an object?**
   - An instance of a class with actual values.

3. **How much memory does a class occupy?**
   - Classes don't occupy memory; objects do.

4. **Is it always necessary to create objects from class?**
   - No, for static methods, you can call without objects.

5. **What are the different ways to create objects in Java?**
   - new keyword, newInstance(), clone(), deserialization, Constructor.newInstance().

6. **What is the difference between a class and an object?**
   - Class is a template; object is an instance.

7. **Can we create an object without a class?**
   - No, objects are always instances of classes.

8. **What is the purpose of a constructor?**
   - To initialize objects.

---
**Navigate**  
[◀ Previous](../OOPS_01_Basics/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_03_Encapsulation/README.md)