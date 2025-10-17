# Encapsulation

## Theory

Encapsulation is the bundling of data (fields) and methods that operate on that data into a single unit (class), while restricting access to the data from outside the class. It's achieved using access modifiers like `private` for data and `public` getters/setters for controlled access.

### Key Points:
- **Data Hiding**: Fields are private, methods are public.
- **Controlled Access**: Use getters (to read) and setters (to modify) with validation.
- **Benefits**: Security, maintainability, flexibility.

### Access Modifiers:
- `private`: Accessible only within the class.
- `public`: Accessible from anywhere.
- `protected`: Accessible within package and subclasses.
- `default` (no modifier): Accessible within package.

## Code Examples
See `EncapsulationExample.java` for a practical implementation with a BankAccount class using private fields and public methods.

## Real-Life Applications
- **Banking**: Account balance is private; deposit/withdraw methods control access.
- **Employee Records**: Salary is encapsulated; HR methods manage updates.
- **Car Systems**: Engine details are hidden; public methods like start/stop provide interface.

## Interview Q&A

1. **What is Encapsulation?**
   - Bundling data and methods, hiding data with access control.

2. **How is Encapsulation achieved in Java?**
   - Using private fields and public getters/setters.

3. **Why is Encapsulation important?**
   - Improves security, reduces complexity, enhances maintainability.

4. **Difference between Encapsulation and Data Hiding?**
   - Data hiding is part of encapsulation; encapsulation includes both bundling and hiding.

5. **Can we achieve Encapsulation without access modifiers?**
   - No, access modifiers are key to restrict access.

6. **What are getters and setters?**
   - Getters return field values; setters modify them with validation.

7. **Advantages of Encapsulation?**
   - Security, flexibility, code reusability, easy testing.

---
**Navigate**  
[◀ Previous](../OOPS_02_ClassesAndObjects/README.md) · [🏠 Index](../index.md) · [Next ▶](../OOPS_04_Inheritance/README.md)