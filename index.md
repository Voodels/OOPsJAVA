# Java OOPs Master Index

“Extract the 20% that gives 80% of results” — Pareto’s Principle. These notes focus on:
- Core concepts interviewers probe repeatedly
- Working code you can run and tweak
- Practice questions that build intuition

Use this index as a launchpad to traverse the complete learning path, jump between topics, or revisit code quickly.

## How to Use These Notes
- Follow the numbered sequence for a curriculum-like flow.
- Each topic folder contains a `README.md` (theory, interview notes, applications) and at least one `.java` file (runnable example or problem set).
- Practice with the `OOPS_11_InterviewQA` and `OOPS_12_CodingProblems` folders after finishing the core concepts.
- Use the cross-topic cheat sheets at the end for quick revision of the four OOP pillars and advanced comparisons.

## Topic Navigator
| # | Folder | Focus | Notes | Code |
|---|--------|-------|-------|------|
| 1 | `OOPS_01_Basics` | Paradigms, need for OOP, four pillars overview | [README](OOPS_01_Basics/README.md) | *Inline snippets* |
| 2 | `OOPS_02_ClassesAndObjects` | Anatomy of classes, objects, memory model | [README](OOPS_02_ClassesAndObjects/README.md) | [Human.java](OOPS_02_ClassesAndObjects/Human.java) |
| 3 | `OOPS_03_Encapsulation` | Getters/setters, validation, data security | [README](OOPS_03_Encapsulation/README.md) | [EncapsulationExample.java](OOPS_03_Encapsulation/EncapsulationExample.java) |
| 4 | `OOPS_04_Inheritance` | Reuse, overriding, constructor chaining | [README](OOPS_04_Inheritance/README.md) | [InheritanceExample.java](OOPS_04_Inheritance/InheritanceExample.java) |
| 5 | `OOPS_05_TypesOfConstructors` | Default/parameterized/copy, overloading | [README](OOPS_05_TypesOfConstructors/README.md) | [ConstructorTypesExample.java](OOPS_05_TypesOfConstructors/ConstructorTypesExample.java) |
| 6 | `OOPS_06_AccessModifiers` | Scope rules, packages, best practices | [README](OOPS_06_AccessModifiers/README.md) | [AccessModifiersExample.java](OOPS_06_AccessModifiers/AccessModifiersExample.java) |
| 7 | `OOPS_07_Polymorphism` | Compile-time vs runtime, dynamic dispatch | [README](OOPS_07_Polymorphism/README.md) | [PolymorphismExample.java](OOPS_07_Polymorphism/PolymorphismExample.java) |
| 8 | `OOPS_08_Abstraction` | Abstract classes vs interfaces, contracts | [README](OOPS_08_Abstraction/README.md) | [AbstractionExample.java](OOPS_08_Abstraction/AbstractionExample.java) |
| 9 | `OOPS_09_InheritanceTypes` | Single/multilevel/hierarchical/multiple | [README](OOPS_09_InheritanceTypes/README.md) | [InheritanceTypesExample.java](OOPS_09_InheritanceTypes/InheritanceTypesExample.java) |
|10 | `OOPS_10_AdvancedTopics` | final/static, inner classes, Object API, shallow vs deep copy, composition | [README](OOPS_10_AdvancedTopics/README.md) | [AdvancedTopicsExample.java](OOPS_10_AdvancedTopics/AdvancedTopicsExample.java) |
|11 | `OOPS_11_InterviewQA` | 12 curated interview Q&A with runnable demos | [README](OOPS_11_InterviewQA/README.md) | [InterviewQAExamples.java](OOPS_11_InterviewQA/InterviewQAExamples.java) |
|12 | `OOPS_12_CodingProblems` | Eight practice problems with solutions | [README](OOPS_12_CodingProblems/README.md) | [CodingProblems.java](OOPS_12_CodingProblems/CodingProblems.java) |

## Detailed Map

### 1. OOPS_01_Basics
- Kick-off theory: why OOP exists, comparison with procedural paradigm, four pillars overview.
- Use for interview intros and “why OOP?” questions.

### 2. OOPS_02_ClassesAndObjects
- Understand memory layout (stack vs heap), method invocation, reference handling.
- Code: `Human.java` demonstrates object creation, field initialization, and behavior binding.

### 3. OOPS_03_Encapsulation
- Learn data hiding, validation logic, immutable patterns.
- Code: `EncapsulationExample.java` shows private fields with business-rule-aware setters.

### 4. OOPS_04_Inheritance
- Master `super`, method overriding, constructor order, and avoiding fragile hierarchies.
- Additional files (`Animal.java`, `ConstructorExample.java`) highlight specialization and chained constructors.

### 5. OOPS_05_TypesOfConstructors
- Covers default, parameterized, copy constructors, and constructor overloading.
- Practice designing safe copy constructors to avoid unwanted shared references.

### 6. OOPS_06_AccessModifiers
- Deep dive into `public`, `private`, `protected`, and package-private scope.
- Example includes package simulation to understand inheritance plus packages.

### 7. OOPS_07_Polymorphism
- Shows compile-time polymorphism (method overloading) versus runtime (method overriding).
- Demonstrates dynamic dispatch using base references pointing to child objects.

### 8. OOPS_08_Abstraction
- Compare abstract classes and interfaces; know when to prefer each.
- Code includes interface default methods and concrete subclasses fulfilling contracts.

### 9. OOPS_09_InheritanceTypes
- Enumerates single, multilevel, hierarchical inheritance; simulates multiple inheritance via interfaces and explains the diamond problem.

### 10. OOPS_10_AdvancedTopics
- Quick-reference for `final`, `static`, inner classes, wrapper types, and core `Object` methods.
- Added demos on shallow vs deep copy (clone vs manual copy) and composition over inheritance (Car with Engine example).

### 11. OOPS_11_InterviewQA
- Twelve frequently asked questions with answers and runnable evidence (`InterviewQAExamples.java`).
- Includes comparisons (shallow vs deep copy), design choices (composition vs inheritance), and singleton patterns.

### 12. OOPS_12_CodingProblems
- Eight progressive exercises (e.g., bank simulation, polymorphic billing) with solutions you can run and modify.
- Ideal for whiteboard prep or coding rounds.

## Quick Reference: The Four Pillars
- **Encapsulation**: OOPS_03; use `BankAccount` example to discuss validation.
- **Inheritance**: OOPS_04 and OOPS_09; highlight `Vehicle -> Car` flow and multiple inheritance pitfalls.
- **Polymorphism**: OOPS_07; `Animal` hierarchy demonstrates overriding.
- **Abstraction**: OOPS_08; abstract `Shape` with `Circle` implementation.

## Advanced Design Comparisons
- **Shallow vs Deep Copy**: Review in OOPS_10 README and run `AdvancedTopicsExample.java` (Employees) or `InterviewQAExamples.java` Q11.
- **Composition over Inheritance**: OOPS_10 README, plus Q12 in `InterviewQAExamples.java`.
- **Object Contract**: Explore `equals`, `hashCode`, `toString`, and `clone` in OOPS_10 code for collection behavior questions.

## Practice Flow Suggestions
1. Complete Topics 1-9 to internalize fundamentals.
2. Study Topic 10 for nuanced interview follow-ups.
3. Run through `InterviewQAExamples.java` to rehearse answers with proof.
4. Attempt `CodingProblems.java` without peeking, then compare solutions.
5. Revisit quick references above before interviews or tests.

Happy learning! Tweak the `.java` files, add logs, or extend the examples to cement the concepts.