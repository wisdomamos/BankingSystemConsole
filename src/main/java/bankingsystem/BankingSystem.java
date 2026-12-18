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

public class BankingSystem {

    // ArrayList from the Java Collections Framework
    private ArrayList<Account> accounts;

    public BankingSystem() {

        accounts = new ArrayList<>();
    }

    // Add a new account
    public boolean addAccount(Account account) {

        if (account == null) {
            return false;
        }

        // Check if account already exists
        if (findAccount(account.getAccountNumber()) != null) {

            return false;
        }

        accounts.add(account);

        return true;
    }

    // Get all accounts
    public ArrayList<Account> getAccounts() {

        return new ArrayList<>(accounts);
    }

    // Linear Search algorithm
    public Account findAccount(String accountNumber) {

        if (accountNumber == null) {
            return null;
        }

        for (int i = 0; i < accounts.size(); i++) {

            if (accounts.get(i).getAccountNumber()
                    .equalsIgnoreCase(accountNumber.trim())) {

                return accounts.get(i);
            }
        }

        return null;
    }

    // Delete an account using Linear Search
    public boolean deleteAccount(String accountNumber) {

        if (accountNumber == null) {
            return false;
        }

        for (int i = 0; i < accounts.size(); i++) {

            if (accounts.get(i).getAccountNumber()
                    .equalsIgnoreCase(accountNumber.trim())) {

                accounts.remove(i);

                return true;
            }
        }

        return false;
    }

    // Bubble Sort algorithm
    public ArrayList<Activity> sortActivities(String accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return null;
        }

        ArrayList<Activity> activities = account.getActivities();

        // Bubble Sort
        for (int i = 0; i < activities.size() - 1; i++) {

            for (int j = 0; j < activities.size() - 1 - i; j++) {

                if (activities.get(j).getAmount()
                        > activities.get(j + 1).getAmount()) {

                    // Swap activities
                    Activity temp = activities.get(j);

                    activities.set(j, activities.get(j + 1));

                    activities.set(j + 1, temp);
                }
            }
        }

        return activities;
    }
}
