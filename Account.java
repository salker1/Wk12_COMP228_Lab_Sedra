package com.va.week12.sa;

import java.util.Objects;

public class Account {
    private int accountId;
    private String holderName;
    private double balance;

    // constructor
    public Account(int accountId, String holderName, double balance) {
        this.accountId = accountId;
        this.holderName = holderName;
        this.balance = balance;
    }

    // (add money)
    public void credit(double amount) {
        balance += amount;
        System.out.println("Credited: $" + amount + " | New Balance: $" + balance);
    }

    // (withdraw money)
    public void debit(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Debited: $" + amount + " | New Balance: $" + balance);
        } else {
            System.out.println("Insufficient balance for debit of $" + amount);
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getHolderName() {
        return holderName;
    }

    public int getAccountId() {
        return accountId;
    }

    @Override
    public String toString() {
        return "Account ID: " + accountId + ", Holder: " + holderName + ", Balance: $" + balance;
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountId, holderName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Account)) return false;
        Account other = (Account) obj;
        return accountId == other.accountId && holderName.equals(other.holderName);
    }
}