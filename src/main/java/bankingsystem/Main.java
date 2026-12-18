/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

/**
 *
 * @author amosa
 */

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {

    static Scanner input = new Scanner(System.in);

    static BankingSystem bank = new BankingSystem();

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 7) {

            System.out.println("\n==================================");
            System.out.println("        JAVA BANKING SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Create a new account");
            System.out.println("2. Display all accounts");
            System.out.println("3. Delete an account");
            System.out.println("4. Deposit money");
            System.out.println("5. Withdraw money");
            System.out.println("6. Display last four activities");
            System.out.println("7. Exit");

            System.out.println("==================================");

            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:
                        createAccount();
                        break;

                    case 2:
                        displayAccounts();
                        break;

                    case 3:
                        deleteAccount();
                        break;

                    case 4:
                        depositMoney();
                        break;

                    case 5:
                        withdrawMoney();
                        break;

                    case 6:
                        displayActivities();
                        break;

                    case 7:
                        System.out.println("Thank you for using the Banking System.");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a number.");
                choice = 0;
            }
        }
    }

    // Create a new account
    public static void createAccount() {

        System.out.println("\n--- CREATE NEW ACCOUNT ---");

        System.out.print("Enter account number: ");
        String number = input.nextLine().trim();

        System.out.print("Enter account holder name: ");
        String name = input.nextLine().trim();

        // Read and check opening date
        String date = readDate();

        // Read and check opening balance
        double balance = readNonNegativeAmount("Enter opening balance: ");

        try {

            Account account = new Account(number, name, date, balance);

            if (bank.addAccount(account)) {

                System.out.println("Account created successfully.");

            } else {

                System.out.println("Account number already exists.");
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display all existing accounts
    public static void displayAccounts() {

        System.out.println("\n--- ALL BANK ACCOUNTS ---");

        ArrayList<Account> accounts = bank.getAccounts();

        if (accounts.isEmpty()) {

            System.out.println("There are no accounts.");

            return;
        }

        System.out.printf("%-15s %-20s %-15s %s%n",
                "Account Number", "Account Holder",
                "Opening Date", "Balance");

        System.out.println("---------------------------------------------------------------");

        for (int i = 0; i < accounts.size(); i++) {

            Account account = accounts.get(i);

            System.out.printf("%-15s %-20s %-15s %.2f%n",
                    account.getAccountNumber(),
                    account.getAccountHolderName(),
                    account.getOpeningDate(),
                    account.getBalance());
        }
    }

    // Delete an account
    public static void deleteAccount() {

        System.out.println("\n--- DELETE ACCOUNT ---");

        System.out.print("Enter account number: ");

        String number = input.nextLine().trim();

        if (bank.deleteAccount(number)) {

            System.out.println("Account deleted successfully.");

        } else {

            System.out.println("Account not found.");
        }
    }

    // Deposit money
    public static void depositMoney() {

        System.out.println("\n--- DEPOSIT MONEY ---");

        System.out.print("Enter account number: ");

        String number = input.nextLine().trim();

        Account account = bank.findAccount(number);

        if (account == null) {

            System.out.println("Account not found.");

            return;
        }

        double amount = readPositiveAmount("Enter deposit amount: ");

        if (account.deposit(amount)) {

            System.out.println("Deposit successful.");

            System.out.printf("New balance: %.2f%n",
                    account.getBalance());

        } else {

            System.out.println("Deposit failed. Please check the amount.");
        }
    }

    // Withdraw money
    public static void withdrawMoney() {

        System.out.println("\n--- WITHDRAW MONEY ---");

        System.out.print("Enter account number: ");

        String number = input.nextLine().trim();

        Account account = bank.findAccount(number);

        if (account == null) {

            System.out.println("Account not found.");

            return;
        }

        double amount = readPositiveAmount("Enter withdrawal amount: ");

        if (account.withdraw(amount)) {

            System.out.println("Withdrawal successful.");

            System.out.printf("New balance: %.2f%n",
                    account.getBalance());

        } else {

            System.out.println("Withdrawal failed. Insufficient balance or invalid amount.");
        }
    }

    // Display the last four activities sorted by amount
    public static void displayActivities() {

        System.out.println("\n--- ACCOUNT ACTIVITIES ---");

        System.out.print("Enter account number: ");

        String number = input.nextLine().trim();

        Account account = bank.findAccount(number);

        if (account == null) {

            System.out.println("Account not found.");

            return;
        }

        ArrayList<Activity> activities = bank.sortActivities(number);

        if (activities.isEmpty()) {

            System.out.println("This account has no activities.");

            return;
        }

        System.out.println("\nAccount Number: " + account.getAccountNumber());

        System.out.println("Account Holder: " + account.getAccountHolderName());

        System.out.println("\nActivities sorted by amount:");

        System.out.println("-----------------------------------------------");

        System.out.printf("%-12s | %10s | %s%n",
                "Type", "Amount", "Date");

        System.out.println("-----------------------------------------------");

        for (int i = 0; i < activities.size(); i++) {

            activities.get(i).displayActivity();
        }

        System.out.println("-----------------------------------------------");
    }

    // Read and validate a date
    public static String readDate() {

        while (true) {

            System.out.print("Enter opening date (yyyy-mm-dd): ");

            String date = input.nextLine().trim();

            try {

                LocalDate.parse(date);

                return date;

            } catch (DateTimeParseException e) {

                System.out.println("Invalid date. Please use yyyy-mm-dd.");
            }
        }
    }

    // Read a positive amount
    public static double readPositiveAmount(String message) {

        while (true) {

            double amount = readAmount(message);

            if (amount > 0 && !Double.isInfinite(amount)) {

                return amount;

            } else {

                System.out.println("Amount must be greater than zero.");
            }
        }
    }

    // Read a non-negative amount
    public static double readNonNegativeAmount(String message) {

        while (true) {

            double amount = readAmount(message);

            if (amount >= 0 && !Double.isInfinite(amount)) {

                return amount;

            } else {

                System.out.println("Amount cannot be negative.");
            }
        }
    }

    // Read a valid number
    public static double readAmount(String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine();

            try {

                double amount = Double.parseDouble(value);

                if (!Double.isNaN(amount) && !Double.isInfinite(amount)) {

                    return amount;
                }

                System.out.println("Please enter a valid amount.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }
}
