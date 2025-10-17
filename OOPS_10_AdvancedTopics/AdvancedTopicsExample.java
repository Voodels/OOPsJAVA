public class AdvancedTopicsExample {

    // 1. Final Keyword
    final static class MathUtils {
        final double PI = 3.14159; // Final variable

        final void calculateArea() { // Final method
            System.out.println("Area calculation");
        }
    }

    // Cannot extend MathUtils: final class
    // static class AdvancedMath extends MathUtils { } // Error

    // 2. Static Keyword
    static class Counter {
        static int count = 0; // Static variable

        Counter() {
            count++;
        }

        static void showCount() { // Static method
            System.out.println("Count: " + count);
        }
    }

    static { // Static block
        System.out.println("Static block executed");
    }

    // 3. Inner Classes
    static class Outer {
        static class StaticNested {
            void display() {
                System.out.println("Static nested class");
            }
        }

        class Inner {
            void display() {
                System.out.println("Inner class");
            }
        }
    }

    // 4. Object Class Methods
    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Person person = (Person) obj;
            return age == person.age && name.equals(person.name);
        }

        @Override
        public int hashCode() {
            return name.hashCode() + age;
        }
    }

    // 5. Wrapper Classes and Autoboxing
    static class WrapperDemo {
        Integer intObj = 10; // Autoboxing: int to Integer
        int primitive = intObj; // Unboxing: Integer to int
    }

    // 6. Shallow Copy vs Deep Copy
    static class Address {
        String city;
        Address(String city) { this.city = city; }
    }

    static class Employee implements Cloneable {
        String name;
        Address address; // Reference to another object

        Employee(String name, String city) {
            this.name = name;
            this.address = new Address(city);
        }

        // Shallow copy: Copies references
        @Override
        protected Object clone() throws CloneNotSupportedException {
            return super.clone(); // Shallow
        }

        // Deep copy: Copies all nested objects
        public Employee deepClone() {
            Employee emp = new Employee(this.name, this.address.city);
            return emp;
        }
    }

    // 7. Composition vs Inheritance
    static class Engine {
        void start() { System.out.println("Engine started"); }
    }

    // Composition: Car has an Engine
    static class CarComposition {
        private Engine engine; // Composition

        CarComposition() {
            this.engine = new Engine();
        }

        void drive() {
            engine.start();
            System.out.println("Car driving");
        }
    }

    // Inheritance: Car is a Vehicle (for comparison)
    static class Vehicle {
        void start() { System.out.println("Vehicle starting"); }
    }

    static class CarInheritance extends Vehicle { // Inheritance
        void drive() {
            start(); // Calls parent
            System.out.println("Car driving");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Final Keyword ===");
        MathUtils utils = new MathUtils();
        System.out.println("PI: " + utils.PI);
        utils.calculateArea();

        System.out.println("\n=== Static Keyword ===");
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter.showCount(); // Static method call

        System.out.println("\n=== Inner Classes ===");
        Outer.StaticNested nested = new Outer.StaticNested();
        nested.display();

        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display();

        System.out.println("\n=== Object Class Methods ===");
        Person p1 = new Person("Alice", 25);
        Person p2 = new Person("Alice", 25);
        System.out.println("toString: " + p1);
        System.out.println("equals: " + p1.equals(p2));
        System.out.println("hashCode p1: " + p1.hashCode());
        System.out.println("hashCode p2: " + p2.hashCode());

        System.out.println("\n=== Wrapper Classes ===");
        WrapperDemo demo = new WrapperDemo();
        System.out.println("Integer object: " + demo.intObj);
        System.out.println("Primitive: " + demo.primitive);

        System.out.println("\n=== Shallow Copy vs Deep Copy ===");
        try {
            Employee emp1 = new Employee("John", "NYC");
            Employee emp2 = (Employee) emp1.clone(); // Shallow copy
            Employee emp3 = emp1.deepClone(); // Deep copy

            System.out.println("Original: " + emp1.name + ", " + emp1.address.city);
            emp2.address.city = "LA"; // Affects emp1 (shallow)
            System.out.println("After shallow copy change: " + emp1.name + ", " + emp1.address.city);
            System.out.println("Shallow copy: " + emp2.name + ", " + emp2.address.city);

            emp3.address.city = "SF"; // Doesn't affect emp1 (deep)
            System.out.println("After deep copy change: " + emp1.name + ", " + emp1.address.city);
            System.out.println("Deep copy: " + emp3.name + ", " + emp3.address.city);
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }

        System.out.println("\n=== Composition vs Inheritance ===");
        System.out.println("Composition (flexible):");
        CarComposition carComp = new CarComposition();
        carComp.drive();

        System.out.println("Inheritance (rigid):");
        CarInheritance carInherit = new CarInheritance();
        carInherit.drive();
    }
}