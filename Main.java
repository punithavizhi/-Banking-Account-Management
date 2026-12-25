
package bankingAccountManagement;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Account> accounts = new ArrayList<>();
        HashSet<Long> accountNumbers = new HashSet<>();
        HashMap<Long, Account> accountMap = new HashMap<>();

        // Activity 1 - Create five accounts

        Account a1 = new Account(
            101L, "Arun", "SBI", "Coimbatore", 25000
        );

        Account a2 = new Account(
            102L, "Priya", "IOB", "Chennai", 35000
        );

        Account a3 = new Account(
            103L, "Kumar", "HDFC", "Madurai", 15000
        );

        Account a4 = new Account(
            104L, "Divya", "ICICI", "Trichy", 45000
        );

        Account a5 = new Account(
            105L, "Rahul", "Canara", "Salem", 10000
        );

        // Register accounts

        registerAccount(a1, accounts, accountNumbers, accountMap);
        registerAccount(a2, accounts, accountNumbers, accountMap);
        registerAccount(a3, accounts, accountNumbers, accountMap);
        registerAccount(a4, accounts, accountNumbers, accountMap);
        registerAccount(a5, accounts, accountNumbers, accountMap);

        // Activity 2 - Test duplicate account

        Account a6 = new Account(
            101L, "Vijay", "SBI", "Chennai", 30000
        );

        registerAccount(a6, accounts, accountNumbers, accountMap);

        // Activity 3 - Search account

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter account number to search: ");
        long searchAccNo = sc.nextLong();

        if (accountMap.containsKey(searchAccNo)) {

            Account found = accountMap.get(searchAccNo);

            System.out.println("Account found!");
            System.out.println("Account Number: " + found.getAccno());
            System.out.println("Name: " + found.getAccName());
            System.out.println("Bank: " + found.getBankName());
            System.out.println("Branch: " + found.getBranch());
            System.out.println("Balance: " + found.getBalance());

        } else {
            System.out.println("Account not found");
        }

        // Activity 4 - Transaction History

        Account testAccount = new Account(
            201L, "TestUser", "SBI", "Chennai", 10000
        );

        testAccount.deposit(5000);

        try {
            testAccount.withdraw(2000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        testAccount.deposit(3000);

        try {
            testAccount.withdraw(50000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        testAccount.displayTransactions();
        testAccount.displayLastFiveTransactions();

        // Activity 5 - Fund Transfer

        System.out.println("\nFUND TRANSFER");

        System.out.print("Enter sender account number: ");
        long senderAccNo = sc.nextLong();

        System.out.print("Enter receiver account number: ");
        long receiverAccNo = sc.nextLong();

        System.out.print("Enter transfer amount: ");
        double amount = sc.nextDouble();

        transferFunds(
            senderAccNo,
            receiverAccNo,
            amount,
            accountMap
        );

        // Activity 3 - Delete account

        System.out.print("\nEnter account number to delete: ");
        long deleteAccNo = sc.nextLong();

        if (accountMap.containsKey(deleteAccNo)) {

            accountMap.remove(deleteAccNo);
            accountNumbers.remove(deleteAccNo);

            accounts.removeIf(
                account -> account.getAccno() == deleteAccNo
            );

            System.out.println("Account deleted successfully!");

        } else {
            System.out.println("Account not found. Cannot delete.");
        }

        System.out.println(
            "\nTotal Registered Accounts: " + accounts.size()
        );

        sc.close();
    }

    // Registration Method

    public static void registerAccount(
            Account account,
            ArrayList<Account> accounts,
            HashSet<Long> accountNumbers,
            HashMap<Long, Account> accountMap) {

        long newAccountNumber = account.getAccno();

        if (accountNumbers.contains(newAccountNumber)) {

            System.out.println(
                "Account already exists: " + newAccountNumber
            );

        } else {

            accountNumbers.add(newAccountNumber);
            accounts.add(account);
            accountMap.put(newAccountNumber, account);

            System.out.println(
                "Account registered: " + newAccountNumber
            );
        }
    }

    // Activity 5 - Fund Transfer Method

    public static void transferFunds(
            long senderAccNo,
            long receiverAccNo,
            double amount,
            HashMap<Long, Account> accountMap) {

        // Check whether both accounts exist

        if (!accountMap.containsKey(senderAccNo)
                || !accountMap.containsKey(receiverAccNo)) {

            System.out.println(
                "Sender or Receiver account not found!"
            );
            return;
        }

        // Retrieve both accounts

        Account sender = accountMap.get(senderAccNo);
        Account receiver = accountMap.get(receiverAccNo);

        // Check same account

        if (senderAccNo == receiverAccNo) {

            System.out.println(
                "Cannot transfer to the same account!"
            );
            return;
        }

        // Validate transfer amount

        if (amount <= 0 || !Double.isFinite(amount)) {

            System.out.println("Invalid transfer amount!");
            return;
        }

        // Check sender balance

        if (amount > sender.getBalance()) {

            System.out.println("Insufficient balance!");
            return;
        }

        // Update both account balances

        sender.transferOut(amount);
        receiver.transferIn(amount);

        System.out.println("Fund transfer successful!");

        System.out.println(
            "Sender Balance: " + sender.getBalance()
        );

        System.out.println(
            "Receiver Balance: " + receiver.getBalance()
        );
    }
}
