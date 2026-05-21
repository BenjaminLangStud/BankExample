package com.example.multithreading;

import com.example.multithreading.exceptions.InsufficientFundsException;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount implements IBankAccount {
    private int balance = 0;
    private final Lock lock = new ReentrantLock();

    @Override
    public int getBalance() {
        return balance;
    }

    /**
     * Deposit money into this bank account
     * @param amount How much to deposit
     */
    @Override
    public void deposit(int amount) {
        lock.lock();
        try {
            balance += amount;
            System.out.println("Deposited " + amount + ". Balance: " + balance);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Withdraw money from this account
     * @param amount How much to withdraw
     * @return How much money has been withdrawn
     * @throws InsufficientFundsException There is not enough money left in this account
     */
    @Override
    public int withdraw(int amount) throws InsufficientFundsException {
        lock.lock();
        try {
            if (balance < amount) {
                throw new InsufficientFundsException();
            }
            balance -= amount;
            return amount;
        } finally {
            lock.unlock();
        }
    }
}
