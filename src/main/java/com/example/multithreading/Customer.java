package com.example.multithreading;

public class Customer implements Runnable {
    private final IBankAccount account;

    public Customer(IBankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        account.deposit(100);
    }
}
