package com.example.multithreading;

public class Main {
    public static void main() {
        int mistakes = 0;
        final int totalRuns = 500;
        for (int j = 0; j < totalRuns; j++) {
            IBankAccount badAccount = new BadBankAccount();
            int balance = testAccount(badAccount);
            if (balance != 300) {
                mistakes++;
            }
        }

        System.out.println("The mistake rate was " + mistakes + " out of " + totalRuns + ". (" + (mistakes > 0 ? totalRuns / mistakes : 0) + "%)");
    }

    private static int testAccount(IBankAccount account) {
        Thread t1 = new Thread(new Customer(account));
        Thread t2 = new Thread(new Customer(account));
        Thread t3 = new Thread(new Customer(account));

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        }

        int balance = account.getBalance();
        return balance;
    }
}
