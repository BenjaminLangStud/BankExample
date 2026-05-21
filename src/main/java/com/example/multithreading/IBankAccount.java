package com.example.multithreading;

import com.example.multithreading.exceptions.InsufficientFundsException;

public interface IBankAccount {
    int getBalance();
    void deposit(int amount);
    int withdraw(int amount) throws InsufficientFundsException;
}
