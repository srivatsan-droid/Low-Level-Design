package OOPS.ClassObjects.Exercise;
class BankAccount1 {
    private String accountNumber;
    private String ownerName;
    private double balance;
    public BankAccount1(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0;
    }

    public boolean deposit(double amount) {
        if(amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if(amount < 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getSummary() {
        return String.format(java.util.Locale.US,
                "%s (%s) | Balance: $%.2f", ownerName, accountNumber, balance);
    }
}
public class BankAccount {
    public static void main(String[] args) {
        BankAccount1 obj = new BankAccount1("ACC-001","Sri");
        System.out.println(obj.deposit(1200.00));
        System.out.println(obj.withdraw(1000.00));
        System.out.println(obj.getSummary());
        System.out.println(obj.getBalance());
    }
}
