class BankAccount{
    // Data members -> In encapsulation, data members are the private fields that hold the state
    // of the object. They are hidden from external access to prevent unauthorized modifications,
    // ensuring data integrity and security. For example, balance and accountHolder are private
    // to control how they are accessed and changed, promoting better code maintainability.
    private String accountHolder;
    private double balance;

    /*
     * Constructor -> A constructor is a special method in a class that is automatically called
     * when an object is created. It initializes the object's fields with provided values,
     * ensuring the object starts in a valid state. In encapsulation, constructors help set
     * initial private data securely, often including validation to enforce business rules
     * like non-negative balances.
     */
    public BankAccount(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Initial balance cannot be negative. Setting to 0.");
            this.balance = 0;
        }
    }

    /**
     * Getters and Setters -> Getters and setters are public methods that provide controlled
     * access to private fields. Getters allow reading field values, while setters enable
     * modification with validation. This is key to encapsulation: data is hidden but accessible
     * through safe interfaces, preventing invalid states and improving flexibility for future changes.
     */
    public String getAccountHolder(){
        return this.accountHolder;
    }

    public double getBalance(){
        return this.balance;
    }

    // Removed setAccountHolder to make accountHolder read-only, as per encapsulation best practices
    // for immutable fields like account holder names.

    public void setBalance(double balance){
        if(balance >= 0){
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }

    // Deposit / Withdraw methods -> These public methods encapsulate business logic for
    // modifying the balance. They include validation to ensure only valid operations occur,
    // demonstrating how encapsulation bundles data and behavior while hiding implementation details.
    public void deposit(double amount){
        if(amount > 0){
            this.balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= this.balance){
            this.balance -= amount;
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Invalid withdraw amount.");
        }
    }
}




public class EncapsulationExample {

    public static void main(String[] args){
        System.out.println("-------Encapsulation Tests -------");

        // Create account with proper initialization
        BankAccount acc1 = new BankAccount("Alice", 1000);
        System.out.println("Account Holder: " + acc1.getAccountHolder());
        System.out.println("Initial Balance: " + acc1.getBalance());

        // Test deposit
        acc1.deposit(500);
        System.out.println("Balance after deposit: " + acc1.getBalance());

        // Test withdraw
        acc1.withdraw(200);
        System.out.println("Balance after withdrawal: " + acc1.getBalance());

        // Test invalid operations
        acc1.deposit(-100);  // Should fail
        acc1.withdraw(2000); // Should fail (insufficient funds)

        // Test setter validation
        acc1.setBalance(-50); // Should fail
        System.out.println("Final Balance: " + acc1.getBalance());
    }
}