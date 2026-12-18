/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

/**
 *
 * @author amosa
 */


import java.time.LocalDate;

public class Account {

    private String accountNumber;
    private String accountHolderName;
    private String openingDate;
    private double balance;

    private ActivityHistory activities;

    public Account(String accountNumber, String accountHolderName,
            String openingDate, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number is required.");
        }

        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name is required.");
        }

        if (openingDate == null || openingDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Opening date is required.");
        }

        if (balance < 0 || Double.isNaN(balance)
                || Double.isInfinite(balance)) {
            throw new IllegalArgumentException("Invalid opening balance.");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.openingDate = openingDate;
        this.balance = balance;

        activities = new ActivityHistory();
    }

    // Get account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Get account holder name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Get opening date
    public String getOpeningDate() {
        return openingDate;
    }

    // Get current balance
    public double getBalance() {
        return balance;
    }

    // Get account activities
    public java.util.ArrayList<Activity> getActivities() {
        return activities.getActivities();
    }

    // Deposit money into the account
    public boolean deposit(double amount) {

        if (!(amount > 0) || Double.isInfinite(amount)
                || Double.isNaN(amount)) {
            return false;
        }

        double newBalance = balance + amount;

        if (Double.isInfinite(newBalance) || Double.isNaN(newBalance)) {
            return false;
        }

        balance = newBalance;

        Activity activity = new Activity(
                TransactionType.DEPOSIT,
                amount,
                LocalDate.now().toString()
        );

        activities.addActivity(activity);

        return true;
    }

    // Withdraw money from the account
    public boolean withdraw(double amount) {

        if (!(amount > 0) || Double.isInfinite(amount)
                || Double.isNaN(amount) || amount > balance) {
            return false;
        }

        balance = balance - amount;

        Activity activity = new Activity(
                TransactionType.WITHDRAWAL,
                amount,
                LocalDate.now().toString()
        );

        activities.addActivity(activity);

        return true;
    }
}
