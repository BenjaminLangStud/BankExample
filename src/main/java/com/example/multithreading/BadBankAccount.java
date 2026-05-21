package com.example.multithreading;

import com.example.multithreading.exceptions.InsufficientFundsException;

public class BadBankAccount implements IBankAccount {
    private int balance = 0;

    @Override
    public int getBalance() {
        return balance;
    }

    @Override
    public void deposit(int amount) {
        balance += amount;
//        System.out.println("Deposited " + amount + ". Balance: " + balance);
    }

    @Override
    public int withdraw(int amount) throws InsufficientFundsException {
        if (balance < amount) {
            throw new InsufficientFundsException();
        }
        balance -= amount;
        return amount;
    }
}
