/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

/**
 *
 * @author amosa
 */


public class Activity {

    private TransactionType transactionType;
    private double amount;
    private String date;

    public Activity(TransactionType transactionType, double amount, String date) {

        if (transactionType == null || amount <= 0
                || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Invalid transaction.");
        }

        this.transactionType = transactionType;
        this.amount = amount;
        this.date = date;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    // Display transaction details
    public void displayActivity() {

        System.out.printf("%-12s | %10.2f | %s%n",
                transactionType, amount, date);
    }
}
