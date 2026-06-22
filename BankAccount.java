package BankAccount;

class Account {

    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        balance -= amount;
    }

    void displayBalance() {
        System.out.println("Balance: " + balance);
    }
}   

public class BankAccount {

    public static void main(String[] args) {

        Account acc = new Account();

        acc.accountHolder = "ADHYASHA";
        acc.balance = 22134;

        acc.deposit(4333);
        acc.withdraw(2323);

        acc.displayBalance();
    }
}
