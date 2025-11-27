package com.va.week12.sa;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class DriverClass_Sedra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create HashSet for accounts
        HashSet<Account> accounts = new HashSet<>();

        // Add one main account
        Account acc1 = new Account(101, "Sedra", 0);
        accounts.add(acc1);

        // add duplicate account
        Account duplicateAcc = new Account(101, "Sedra", 0);
        accounts.add(duplicateAcc);

        System.out.println("Number of accounts stored in HashSet: " + accounts.size());
        System.out.println("(Duplicate account ignored automatically)\n");

        // Perform transactions
        int totalTransactions = 0;

        System.out.println("Enter 5 amounts to credit:");
        for (int i = 0; i < 5; i++) {
            double amount = sc.nextDouble();
            acc1.credit(amount);
            totalTransactions++;
        }

        System.out.println("\nEnter 3 amounts to debit:");
        for (int i = 0; i < 3; i++) {
            double amount = sc.nextDouble();
            acc1.debit(amount);
            totalTransactions++;
        }

        // Show number of transactions
        System.out.println("\nTotal Transactions: " + totalTransactions);

        // Show final balance
        System.out.println("Final Balance: $" + acc1.getBalance());

        // Iterate using Iterator
        System.out.println("\nIterating through HashSet (Account Info):");
        Iterator<Account> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        sc.close();
    }
}