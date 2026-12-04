package misc;

class BankAccount {
    private double balance;              // hidden from outside

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;                    // rejected, balance protected
    }

    public double getBalance() {         // getter
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.deposit(1000);
        acc.withdraw(300);
        System.out.println(acc.getBalance());   // 700.0
       // acc.balance = (999999);   // ERROR: balance has private access
    }
}