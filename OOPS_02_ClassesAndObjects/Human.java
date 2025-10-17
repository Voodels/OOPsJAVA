// Class -> A class is like a blueprint or template for creating objects in the real world.
// It's a user-defined data type that bundles together data (fields) and behaviors (methods)
// into a single, cohesive unit. Imagine a class as a cookie cutter: it defines the shape
// and structure, allowing you to create multiple "cookies" (objects) that share the same
// design but can have different fillings or customizations. This promotes code reusability,
// modularity, and makes complex systems easier to manage and understand – a key reason
// why OOPs is powerful for building scalable software.
class Person {

    // Data members -> Data members are the variables declared inside a class that represent
    // the characteristics or state of the objects created from that class. They are like the
    // properties or attributes of a real-world entity. For instance, in a Person class,
    // data members like name, age, and profession define "what" the person is – their identity
    // and traits. These fields hold the data that makes each object unique, enabling
    // encapsulation and data hiding for better security and maintainability.
    String name;
    int age;
    String profession;

    // Methods -> Methods are the functions defined in a class that define the behaviors
    // or actions of the objects. They operate on the data members and can perform
    // computations, output results, or interact with other objects. In the Person class,
    // the introduce() method showcases how methods can use data members to create
    // personalized introductions, highlighting OOPs' ability to model real-world
    // interactions and encapsulate logic for better code organization and reusability.
    void introduce(){
        System.out.println("Hello, my name is " + name + ", I am " + age + " years old and I work as a " + profession + ".");
    }

}
public class Human {
    // Main method -> The main method is the entry point of any Java program.
    // It's a special static method that the JVM looks for to start execution.
    // In OOPs context, it's where we instantiate classes (create objects) and invoke
    // their methods, demonstrating how classes and objects come together to build
    // functional applications. This method allows us to test and run our OOPs concepts in action.
    public static void main(String[] args) {
        // Creating Human object -> Similar to above, this creates an instance of the Person class,
        // assigning specific values to its data members. This illustrates object instantiation
        // and how objects encapsulate data and behavior, allowing for personalized interactions
        // like the introduce() method call below.
        Person h1 = new Person();
        h1.name = "Vighnesh";
        h1.age = 24;
        h1.profession = "Software Engineer" ;
        h1.introduce();

    }
}