package day12;
class Bank {

    // Static variable
    static String bankName = "SBI Bank";

    // Private variables (Encapsulation)
    private String name;
    private int accountNo;
    private double balance;

    // Static block
    static {
        System.out.println("Welcome to SBI Bank");
    }

    // Constructor
    public Bank(String name, int accountNo, double balance) {

        this.name = name;
        this.accountNo = accountNo;
        this.balance = balance;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setName(String name) {
        this.name = name;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // Check balance method
    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    // Display method
    public void display() {

        System.out.println("Bank: " + bankName);
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNo);
        System.out.println("Balance: " + balance);
    }

    // Static method
    public static void bankDetails() {
        System.out.println("Bank Name: " + bankName);
    }
}

public class Main {

    public static void main(String[] args) {

        // Object creation
        Bank b1 = new Bank("Arun", 101, 5000);

        // Calling methods
        b1.display();

        b1.deposit(1000);

        b1.checkBalance();

        b1.withdraw(500);

        b1.checkBalance();

        // Calling static method
        Bank.bankDetails();
    }
}