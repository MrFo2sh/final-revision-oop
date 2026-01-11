package Question4;

import java.util.ArrayList;

public abstract class BankAccount {
    String accountNumber;
    double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    abstract double calculateInterest();

    void deposit(double amount) {
        if (amount < 0)
            throw new IllegalArgumentException("Amount must be greater than 0");
        balance += amount;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", interest=" + calculateInterest() +
                "}\n";
    }

    public static void main(String[] args) {
        ArrayList<BankAccount> accounts = new ArrayList<>();

        accounts.add(new SavingAccount("Saving#1-asd21123213", 10000, 0.2));
        accounts.add(new SavingAccount("Saving#2-asd21123213", 10000, 0.4));
        accounts.add(new CurrentAccount("Current#1-asd21123213", 10000));

        // System.out.println(accounts);

        for (BankAccount ba : accounts)
            if (ba instanceof SavingAccount)
                System.out.println(ba);
    }
}

class SavingAccount extends BankAccount {

    double interestRate;

    public SavingAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    double calculateInterest() {
        return interestRate * balance;
    }

}

class CurrentAccount extends BankAccount {
    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    double calculateInterest() {
        return 0;
    }
}

// ┌─────────────────────────────────────┐
// │ <<abstract>> │
// │ BankAccount │
// ├─────────────────────────────────────┤
// │ - accountNumber: String │
// │ - balance: double │
// ├─────────────────────────────────────┤
// │ + BankAccount(String, double) │
// │ + deposit(double): void │
// │ + <abstract> calculateInterest(): double │
// │ + toString(): String │
// │ + main(String[]): void │
// └─────────────────────────────────────┘
// △
// │
// ┌───────┴───────┐
// │ │
// │ │
// ┌─────┴─────────┐ ┌───┴──────────────┐
// │ SavingAccount │ │ CurrentAccount │
// ├───────────────┤ ├──────────────────┤
// │ - interestRate│ │ │
// │ : double │ │ │
// ├───────────────┤ ├──────────────────┤
// │ + SavingAcc...│ │ + CurrentAcc... │
// │ (String, │ │ (String, │
// │ double, │ │ double) │
// │ double) │ │ + calculateIn... │
// │ + calculateIn.│ │ (): double │
// │ (): double │ │ │
// └───────────────┘ └──────────────────┘
