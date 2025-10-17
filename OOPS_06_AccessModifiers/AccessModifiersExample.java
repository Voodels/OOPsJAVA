// Example demonstrating access modifiers
public class AccessModifiersExample {

    public String publicField = "Public";  // Accessible everywhere
    private String privateField = "Private";  // Only in this class
    protected String protectedField = "Protected";  // Class, package, subclasses
    String defaultField = "Default";  // Package only

    public void showAccess() {
        System.out.println("Public: " + publicField);
        System.out.println("Private: " + privateField);
        System.out.println("Protected: " + protectedField);
        System.out.println("Default: " + defaultField);
    }
}

class SubClass extends AccessModifiersExample {
    void testProtected() {
        // Can access protected and public
        System.out.println("Protected from subclass: " + protectedField);
        System.out.println("Public from subclass: " + publicField);
        // Cannot access private or default from outside package
    }
}