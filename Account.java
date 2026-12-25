
package bankingAccountManagement;

import java.util.ArrayList;

public class Account {

    private long accno;
    private String accName;
    private String bankName;
    private String branch;
    private double balance;

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public Account(long accno, String accName, String bankName,
                   String branch, double balance) {

        if (balance < 0 || !Double.isFinite(balance)) {
            throw new IllegalArgumentException("Invalid balance");
        }

        this.accno = accno;
        this.accName = accName;
        this.bankName = bankName;
        this.branch = branch;
        this.balance = balance;
    }

    // Getters
    public long getAccno() {
        return accno;
    }

    public String getAccName() {
        return accName;
    }

    public String getBankName() {
        return bankName;
    }

    public String getBranch() {
        return branch;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero"
            );
        }

        balance = balance + amount;
        transactions.add(new Transaction("Deposit", amount));

        System.out.println("Deposit successful!");
    }

    // Withdrawal
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero"
            );
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance!"
            );
        }

        balance = balance - amount;
        transactions.add(new Transaction("Withdrawal", amount));

        System.out.println("Withdrawal successful!");
    }

    // Display all transactions
    public void displayTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }

        System.out.println("ALL TRANSACTIONS");

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }

    // Display last five transactions
    public void displayLastFiveTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }

        System.out.println("LAST FIVE TRANSACTIONS");

        int start = Math.max(0, transactions.size() - 5);

        for (int i = start; i < transactions.size(); i++) {
            transactions.get(i).displayTransaction();
        }
    }

    // Fund transfer - sender
    public void transferOut(double amount) {
        balance = balance - amount;
        transactions.add(new Transaction("Transfer Sent", amount));
    }

    // Fund transfer - receiver
    public void transferIn(double amount) {
        balance = balance + amount;
        transactions.add(new Transaction("Transfer Received", amount));
    }
}
