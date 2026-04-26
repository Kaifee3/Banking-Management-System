import java.util.*;

class BankAccount {
    private int accountNumber;
    private String name;
    private double balance;

    public BankAccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

class SavingAccount extends BankAccount {
    private double interestRate;

    public SavingAccount(int accountNumber, String name, double balance, double interestRate) {
        super(accountNumber, name, balance);
        this.interestRate = interestRate;
    }

    public void calculateInterest() {
        double interest = getBalance() * (interestRate / 100);
        deposit(interest);
        System.out.println("Interest Added: " + interest);
    }
}

class CurrentAccount extends BankAccount {
    private double overLimit;

    public CurrentAccount(int accountNumber, String name, double balance, double overLimit) {
        super(accountNumber, name, balance);
        this.overLimit = overLimit;
    }
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (getBalance() + overLimit) >= amount) {
            double newBalance = getBalance() - amount;
            System.out.println("New Balance in current account: "+newBalance);
            super.withdraw(newBalance);
        } else {
            System.out.println("Withdrawal exceeds balance limit.");
        }
    }
}

public class BankingManagementSystem {
    public static void main(String[] args) {
        SavingAccount s = new SavingAccount(101, "Rahul", 5000.00, 5);
        CurrentAccount c = new CurrentAccount(102,"Aman",7250,1000);
        s.display();
        s.calculateInterest();

        s.display();
        s.deposit(2000);
       // c.display();
        c.withdraw(9000);
        //System.out.println(s.getBalance());
    }
}
